import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

public final class CutoffBenchmark {
    private static final int[] CUTOFFS = {1, 4, 7, 10, 12, 16, 24, 32, 48, 64, 96, 128};
    private static final String[] TYPES = {"file", "random", "ascending", "descending", "equal"};
    private static final int[] SIZES = {1000, 1500, 2000, 4000, 5300, 8000};
    private static final int RANDOM_SAMPLES = 4;
    private static final int BATCH = 12;
    private static final int WARMUP_ROUNDS = 4;
    private static final int MEASURED_ROUNDS = 9;

    private static final class Workload {
        final String type;
        final int size;
        final int[][] inputs;
        final int[][] expected;

        Workload(String type, int size, int[][] inputs) {
            this.type = type;
            this.size = size;
            this.inputs = inputs;
            expected = new int[inputs.length][];
            for (int i = 0; i < inputs.length; i++) {
                expected[i] = inputs[i].clone();
                Arrays.sort(expected[i]);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 3) {
            throw new IllegalArgumentException("Usage: CutoffBenchmark prepare <data.zip> <forks>"
                    + " or measure <data.zip> <fork>");
        }
        Path data = Paths.get(args[1]);
        int fork = Integer.parseInt(args[2]);
        if (fork < 1) {
            throw new IllegalArgumentException("Fork number or count must be positive");
        }
        if (args[0].equals("prepare")) {
            prepare(data, fork);
        } else if (args[0].equals("measure")) {
            measure(data, fork);
        } else {
            throw new IllegalArgumentException("Unknown command: " + args[0]);
        }
    }

    private static String name(String type, int size, int fork, int sample) {
        if (type.equals("random")) {
            return type + "/fork-" + fork + "/" + size + "-" + sample + ".txt";
        }
        return type + "/" + size + ".txt";
    }

    private static int samples(String type) {
        return type.equals("random") ? RANDOM_SAMPLES : 1;
    }

    private static void prepare(Path data, int forks) throws IOException {
        try (ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(data))) {
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(zip, StandardCharsets.UTF_8));
            for (String type : TYPES) {
                for (int size : SIZES) {
                    int lastFork = type.equals("random") ? forks : 1;
                    for (int fork = 1; fork <= lastFork; fork++) {
                        for (int sample = 0; sample < samples(type); sample++) {
                            ZipEntry entry = new ZipEntry(name(type, size, fork, sample));
                            entry.setTime(0);
                            zip.putNextEntry(entry);
                            int[] values = input(type, size, 10_000 * fork + sample);
                            for (int value : values) {
                                writer.write(Integer.toString(value));
                                writer.write('\n');
                            }
                            writer.flush();
                            zip.closeEntry();
                        }
                    }
                }
            }
        }
    }

    private static int[] input(String type, int size, int seedIndex) {
        if (type.equals("file")) {
            // Preserve exact inputs at the original sizes and take prefixes for the extra sizes.
            int sourceSize = size == 1500 ? 2000 : size == 5300 ? 8000 : size;
            int[] values = BenchmarkData.create(type, sourceSize, seedIndex);
            return size == sourceSize ? values : Arrays.copyOf(values, size);
        }
        return BenchmarkData.create(type, size, seedIndex);
    }

    private static int[] read(ZipFile zip, String entryName, int size) throws IOException {
        ZipEntry entry = zip.getEntry(entryName);
        if (entry == null) {
            throw new IOException("Missing dataset: " + entryName);
        }
        try (BufferedReader input = new BufferedReader(new InputStreamReader(
                zip.getInputStream(entry), StandardCharsets.UTF_8))) {
            int[] values = new int[size];
            for (int i = 0; i < size; i++) {
                values[i] = Integer.parseInt(input.readLine());
            }
            if (input.readLine() != null) {
                throw new IOException("Unexpected array length: " + entryName);
            }
            return values;
        }
    }

    private static void measure(Path data, int fork) throws IOException {
        List<Workload> workloads = new ArrayList<>();
        try (ZipFile zip = new ZipFile(data.toFile())) {
            for (String type : TYPES) {
                for (int size : SIZES) {
                    int[][] inputs = new int[samples(type)][];
                    for (int i = 0; i < inputs.length; i++) {
                        inputs[i] = read(zip, name(type, size, fork, i), size);
                    }
                    workloads.add(new Workload(type, size, inputs));
                }
            }
        }

        Random random = new Random(262_705L + fork);
        List<Integer> order = new ArrayList<>();
        for (int cutoff : CUTOFFS) {
            order.add(cutoff);
        }
        System.out.println("fork,type,size,round,cutoff,batch,elapsed_ns");
        for (int round = 1 - WARMUP_ROUNDS; round <= MEASURED_ROUNDS; round++) {
            Collections.shuffle(workloads, random);
            for (Workload workload : workloads) {
                Collections.shuffle(order, random);
                for (int cutoff : order) {
                    long elapsed = timeBatch(workload, cutoff);
                    if (round > 0) {
                        System.out.println(fork + "," + workload.type + "," + workload.size + ","
                                + round + "," + cutoff + "," + BATCH + "," + elapsed);
                    }
                }
            }
        }
    }

    private static long timeBatch(Workload workload, int cutoff) {
        int[][] values = new int[BATCH][];
        for (int i = 0; i < BATCH; i++) {
            values[i] = workload.inputs[i % workload.inputs.length].clone();
        }

        long start = System.nanoTime();
        for (int[] array : values) {
            MergeCutoff.sort(array, cutoff);
        }
        long elapsed = System.nanoTime() - start;

        for (int i = 0; i < BATCH; i++) {
            if (!Arrays.equals(values[i], workload.expected[i % workload.expected.length])) {
                throw new AssertionError("Incorrect sort: " + workload.type + ", N=" + workload.size
                        + ", cutoff=" + cutoff);
            }
        }
        return elapsed;
    }
}

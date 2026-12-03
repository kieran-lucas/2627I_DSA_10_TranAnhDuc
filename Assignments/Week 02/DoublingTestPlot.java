import edu.princeton.cs.algs4.StdDraw;
import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.ThreeSum;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DoublingTestPlot {
    private static final int FIRST_N = 250;
    private static volatile int count;

    public static double timeTrial(int n) {
        int[] values = new int[n];
        for (int i = 0; i < n; i++) {
            values[i] = StdRandom.uniformInt(-1_000_000, 1_000_000);
        }
        long start = System.nanoTime();
        count = ThreeSum.count(values);
        return Math.max(1L, System.nanoTime() - start) / 1e9;
    }

    public static void main(String[] args) {
        boolean dataOnly = args.length > 0 && args[0].equals("--data");
        int offset = dataOnly ? 1 : 0;
        int maxN = args.length > offset ? Integer.parseInt(args[offset]) : 4000;
        int repetitions = args.length > offset + 1 ? Integer.parseInt(args[offset + 1]) : 3;
        if (maxN < FIRST_N || repetitions < 1 || args.length > offset + 2) {
            throw new IllegalArgumentException("Usage: DoublingTestPlot [--data] [maxN>=250] [trials>=1]");
        }

        StdRandom.setSeed(2627L);
        for (int i = 0; i < 8; i++) {
            timeTrial(FIRST_N);
        }
        List<double[]> points = new ArrayList<>();
        List<double[]> logPoints = new ArrayList<>();
        System.out.println("N,seconds,log10_N,log10_seconds");
        for (int n = FIRST_N; ; n *= 2) {
            double seconds = 0;
            for (int trial = 0; trial < repetitions; trial++) {
                seconds += timeTrial(n);
            }
            seconds /= repetitions;
            double logN = Math.log10(n);
            double logTime = Math.log10(seconds);
            points.add(new double[] {n, seconds});
            logPoints.add(new double[] {logN, logTime});
            System.out.printf(Locale.ROOT, "%d,%.9f,%.9f,%.9f%n", n, seconds, logN, logTime);
            if (n > maxN / 2) {
                break;
            }
        }

        if (!dataOnly) {
            StdDraw.setCanvasSize(1080, 480);
            StdDraw.enableDoubleBuffering();
            draw(points, 0.08, 0.46, "Time vs. N", "N", "seconds");
            draw(logPoints, 0.59, 0.97, "Log-log", "log10 N", "log10 seconds");
            StdDraw.show();
        }
    }

    private static void draw(List<double[]> points, double left, double right,
                             String title, String xLabel, String yLabel) {
        double bottom = 0.18;
        double top = 0.86;
        double[] xRange = range(points, 0);
        double[] yRange = range(points, 1);

        StdDraw.setPenColor(StdDraw.BLACK);
        StdDraw.setPenRadius(0.002);
        StdDraw.line(left, bottom, right, bottom);
        StdDraw.line(left, bottom, left, top);
        StdDraw.text((left + right) / 2, 0.94, title);
        StdDraw.text((left + right) / 2, 0.05, xLabel);
        StdDraw.text(left - 0.056, (bottom + top) / 2, yLabel, 90);
        for (int tick = 0; tick <= 4; tick++) {
            double fraction = tick / 4.0;
            double x = left + fraction * (right - left);
            double y = bottom + fraction * (top - bottom);
            StdDraw.line(x, bottom, x, bottom - 0.012);
            StdDraw.line(left, y, left - 0.008, y);
            StdDraw.text(x, bottom - 0.047, tickLabel(xRange, fraction));
            StdDraw.textRight(left - 0.01, y, tickLabel(yRange, fraction));
        }

        StdDraw.setPenColor(StdDraw.BLUE);
        StdDraw.setPenRadius(0.012);
        for (double[] point : points) {
            double x = left + (right - left) * fraction(point[0], xRange);
            double y = bottom + (top - bottom) * fraction(point[1], yRange);
            StdDraw.point(x, y);
        }
    }

    private static double[] range(List<double[]> points, int axis) {
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;
        for (double[] point : points) {
            min = Math.min(min, point[axis]);
            max = Math.max(max, point[axis]);
        }
        double pad = min == max ? Math.max(Math.abs(min) * 0.05, 1e-9) : (max - min) * 0.06;
        return new double[] {min - pad, max + pad};
    }

    private static double fraction(double value, double[] range) {
        return (value - range[0]) / (range[1] - range[0]);
    }

    private static String tickLabel(double[] range, double fraction) {
        return String.format(Locale.ROOT, "%.3g", range[0] + fraction * (range[1] - range[0]));
    }
}

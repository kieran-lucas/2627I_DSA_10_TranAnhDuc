import argparse
import csv
from collections import defaultdict
from math import exp, log
from pathlib import Path
from statistics import median


def geometric_mean(values):
    values = list(values)
    return exp(sum(log(value) for value in values) / len(values))


def read_ratios(path):
    batches = defaultdict(dict)
    with path.open(encoding="utf-8", newline="") as source:
        for row in csv.DictReader(source):
            case = (int(row["fork"]), row["type"], int(row["size"]))
            cutoff, batch, elapsed = (int(row[key]) for key in ("cutoff", "batch", "elapsed_ns"))
            round_id = int(row["round"])
            timings = batches[case + (cutoff,)]
            if cutoff < 1 or batch < 1 or elapsed < 1 or round_id in timings:
                raise ValueError(f"Invalid or repeated sample: {row}")
            timings[round_id] = elapsed / batch

    cutoffs_by_case = defaultdict(set)
    all_cutoffs = set()
    round_ids = {round_id for timings in batches.values() for round_id in timings}
    for (*case, cutoff), timings in batches.items():
        if set(timings) != round_ids:
            raise ValueError(f"Incomplete rounds for {case}, cutoff {cutoff}")
        cutoffs_by_case[tuple(case)].add(cutoff)
        all_cutoffs.add(cutoff)
    if 1 not in all_cutoffs or any(cutoffs != all_cutoffs for cutoffs in cutoffs_by_case.values()):
        raise ValueError("Each workload must have the same cutoffs, including baseline 1")

    medians = {key: median(timings.values()) for key, timings in batches.items()}
    return {
        key: value / medians[key[:-1] + (1,)]
        for key, value in medians.items()
    }


def score_by_cutoff(ratios, cutoffs, types=None):
    return {
        cutoff: geometric_mean(
            value
            for (_, kind, _, candidate), value in ratios.items()
            if candidate == cutoff and (types is None or kind in types)
        )
        for cutoff in cutoffs
    }


def plot(path, ratios, cutoffs, scores, types):
    import matplotlib

    matplotlib.use("Agg")
    import matplotlib.pyplot as plt

    winner = min(scores, key=scores.get)
    comparison = score_by_cutoff(ratios, cutoffs, {"file", "random"})
    names = {
        "file": "Tệp Princeton",
        "random": "Ngẫu nhiên",
        "ascending": "Tăng dần",
        "descending": "Giảm dần",
        "equal": "Bằng nhau",
    }

    fig, (overall, by_type) = plt.subplots(1, 2, figsize=(11.5, 4.4), sharey=True, layout="constrained")
    xs = range(len(cutoffs))
    overall.plot(xs, [scores[c] for c in cutoffs], "o-", color="#125e8a", label="Mọi loại dữ liệu")
    overall.plot(
        xs, [comparison[c] for c in cutoffs], "s--", color="#a74a1b", label="Tệp và ngẫu nhiên"
    )
    position = cutoffs.index(winner)
    overall.annotate(
        f"Cutoff {winner}",
        (position, scores[winner]),
        xytext=(0, -16),
        textcoords="offset points",
        ha="center",
        color="#125e8a",
    )
    for kind in types:
        series = score_by_cutoff(ratios, cutoffs, {kind})
        by_type.plot(xs, [series[c] for c in cutoffs], marker=".", label=names.get(kind, kind))
    for ax in (overall, by_type):
        ax.set_xticks(list(xs), cutoffs, rotation=45)
        ax.set_xlabel("Cutoff")
        ax.axhline(1.0, color="#767676", linewidth=0.8, linestyle=":")
        ax.grid(axis="y", alpha=0.25)
        ax.legend(loc="best", fontsize=9)
    overall.set_title("Tổng hợp theo tập dữ liệu")
    overall.set_ylabel("Tỷ số thời gian so với cutoff 1")
    by_type.set_title("Theo loại đầu vào")
    fig.savefig(path, dpi=170)
    plt.close(fig)


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("measurements", type=Path, nargs="?", default=Path(__file__).with_name("measurements.csv"))
    parser.add_argument("--plot", type=Path)
    args = parser.parse_args()

    ratios = read_ratios(args.measurements)
    cutoffs = sorted({cutoff for _, _, _, cutoff in ratios})
    types = sorted({kind for _, kind, _, _ in ratios})
    scores = score_by_cutoff(ratios, cutoffs)
    profiles = {kind: score_by_cutoff(ratios, cutoffs, {kind}) for kind in types}
    forks = sorted({fork for fork, _, _, _ in ratios})
    print(",".join(["cutoff", "overall", *types]))
    for cutoff in cutoffs:
        values = [scores[cutoff], *(profiles[kind][cutoff] for kind in types)]
        print(",".join([str(cutoff), *(f"{value:.6f}" for value in values)]))
    for fork in forks:
        subset = {key: ratio for key, ratio in ratios.items() if key[0] == fork}
        per_fork = score_by_cutoff(subset, cutoffs)
        winner = min(per_fork, key=per_fork.get)
        print(f"JVM {fork}: best={winner}, ratio={per_fork[winner]:.6f}")
    if args.plot:
        plot(args.plot, ratios, cutoffs, scores, types)


if __name__ == "__main__":
    main()

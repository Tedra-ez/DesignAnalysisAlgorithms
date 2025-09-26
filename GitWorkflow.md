# Git Workflow (Assignment 1)

## Branches
- `main` – stable releases (`v0.1`, `v1.0`)
- `feature/metrics` – Metrics class
- `feature/mergesort` – MergeSort + tests
- `feature/quicksort` – QuickSort + tests
- `feature/select` – SelectMoM + tests
- `feature/closest` – ClosestPair + tests
- `docs/report` – README.md

## Commit History
```
init: maven project setup, junit5, readme
feat(metrics): counters, depth tracker
feat(mergesort): baseline mergesort + buffer + cutoff + tests
feat(quicksort): randomized pivot, smaller-first recursion + tests
feat(select): deterministic select (MoM5) + tests
feat(closest): divide-and-conquer closest pair + tests
docs(report): architecture notes, recurrences, plots
release: v1.0
```

## Git Commands Example
```bash
git checkout -b feature/metrics
git add src/util/Metrics.java
git commit -m "feat(metrics): counters, depth tracker"

git checkout -b feature/mergesort
git add src/algorithms/MergeSort.java src/test/java/algorithms/MergeSortTest.java
git commit -m "feat(mergesort): baseline mergesort + buffer + cutoff + tests"
```

## Git Graph
```
main ──●──●──●──●──●──●──●──●──●
        ↑  ↑  ↑  ↑  ↑  ↑  ↑  ↑
       init metrics mergesort quicksort select closest report release
```

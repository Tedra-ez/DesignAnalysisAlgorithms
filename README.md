# Assignment 1 – Divide & Conquer Algorithms

## 1. Architecture Notes
The code is organized into packages:
- `algorithms/` – implementations of algorithms
- `util/` – helper classes (`Metrics`)
- `Main.java` – entry point for experiments
- `test/algorithms/` – JUnit5 tests

**Control of recursion depth and allocations:**
- *MergeSort* – one shared buffer, insertion sort cutoff for small subarrays.
- *QuickSort* – randomized pivot, recursion only on smaller part, iterative handling of larger part.
- *SelectMoM* – Median-of-Medians, in-place partition, recursion only on the needed side.
- *ClosestPair* – divide-and-conquer, strip by y with ≤7–8 neighbors.

Metrics (`Metrics`) track:
- number of comparisons,
- number of allocations,
- maximum recursion depth.

---

## 2. Recurrence Analysis

### MergeSort
```
T(n) = 2T(n/2) + Θ(n)
```
Method: Master Theorem (Case 2) → `Θ(n log n)`.

### QuickSort
Average case:
```
T(n) ≈ 2T(n/2) + Θ(n) → Θ(n log n)
```
Worst case: `Θ(n²)`.  
Optimization *smaller-first recursion* keeps depth ≈ `O(log n)`.

### SelectMoM
```
T(n) ≤ T(n/5) + T(7n/10) + Θ(n)
```
Method: Akra–Bazzi → `Θ(n)`.

### Closest Pair
```
T(n) = 2T(n/2) + Θ(n)
```
Method: Master Theorem (Case 2) → `Θ(n log n)`.

---

## 3. Experimental Results
Collected metrics:
- time (ns),
- comparisons,
- allocations,
- maxDepth.

Expected trends:
- MergeSort and ClosestPair → `n log n`.
- QuickSort → `n log n` on average.
- SelectMoM → linear growth.
- maxDepth → about log₂(n).

---

## 4. Summary
- Theoretical analysis (Master, Akra–Bazzi) matched practice.  
- MergeSort benefits from cutoff.  
- QuickSort benefits from cache locality, but results depend on pivot.  
- Closest Pair affected by sorting by y.  
- SelectMoM is linear but with higher constant factor.

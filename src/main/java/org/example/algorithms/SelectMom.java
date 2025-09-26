package org.example.algorithms;
import org.example.util.Metrics;

import java.util.Arrays;


public class SelectMom {
    public static int select(int[] a, int k, Metrics m) {
        if (a == null || a.length == 0) throw new IllegalArgumentException("empty");
        if (k < 0 || k >= a.length) throw new IllegalArgumentException("k out of range");
        return select(a, 0, a.length - 1, k, m);
    }

    private static int select(int[] a, int lo, int hi, int k, Metrics m) {
        if (lo == hi) return a[lo];
        m.enterRecursion();

        int pivot = medianOfMedians(a, lo, hi, m);
        int p = partitionAroundPivotValue(a, lo, hi, pivot, m);
        int rank = p - lo;

        int res;
        if (k == rank) res = a[p];
        else if (k < rank) res = select(a, lo, p - 1, k, m);
        else res = select(a, p + 1, hi, k - rank - 1, m);

        m.exitRecursion();
        return res;
    }

    private static int medianOfMedians(int[] a, int lo, int hi, Metrics m) {
        int n = hi - lo + 1;
        if (n < 5) {
            Arrays.sort(a, lo, hi + 1);
            return a[lo + n / 2];
        }

        int groups = (n + 4) / 5;
        for (int g = 0; g < groups; g++) {
            int start = lo + g * 5;
            int end   = Math.min(start + 4, hi);
            Arrays.sort(a, start, end + 1);
            int medianIdx = start + (end - start) / 2;

            swap(a, lo + g, medianIdx);
        }

        return medianOfMedians(a, lo, lo + groups - 1, m);
    }

    private static int partitionAroundPivotValue(int[] a, int lo, int hi, int pivot, Metrics m) {
        int i = lo, j = hi;
        while (i <= j) {
            while (i <= hi) { m.incComparisons(); if (a[i] <  pivot) i++; else break; }
            while (j >= lo) { m.incComparisons(); if (a[j] >  pivot) j--; else break; }
            if (i <= j) { swap(a, i, j); i++; j--; }
        }

        for (int t = j + 1; t < i; t++) {
            if (a[t] == pivot) return t;
        }

        return Math.max(lo, Math.min(hi, j));
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
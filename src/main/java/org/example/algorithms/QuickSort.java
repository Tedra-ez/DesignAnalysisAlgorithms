package org.example.algorithms;

import org.example.util.Metrics;

import java.util.Random;


public class QuickSort {
    private static final Random RNG = new Random();

    public static void sort(int[] a, Metrics m) {
        if (a == null || a.length < 2) return;
        sort(a, 0, a.length - 1, m);
    }

    private static void sort(int[] a, int lo, int hi, Metrics m) {
        while (lo < hi) {
            m.enterRecursion();

            int pIdx = lo + RNG.nextInt(hi - lo + 1);
            swap(a, pIdx, hi);
            int p = partitionLomuto(a, lo, hi, m);

            int leftSize  = p - 1 - lo + 1;
            int rightSize = hi - (p + 1) + 1;
            if (leftSize < rightSize) {
                if (lo < p - 1) sort(a, lo, p - 1, m);
                lo = p + 1;
            } else {
                if (p + 1 < hi) sort(a, p + 1, hi, m);
                hi = p - 1;
            }

            m.exitRecursion();
        }
    }

    private static int partitionLomuto(int[] a, int lo, int hi, Metrics m) {
        int pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            m.incComparisons();
            if (a[j] < pivot) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        return i;
    }

    private static void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
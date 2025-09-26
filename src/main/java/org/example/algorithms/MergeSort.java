package org.example.algorithms;

import org.example.util.Metrics;

public class MergeSort {
    private static final int CUTOFF = 16;
    public static void sort(int[] a, Metrics m) {
        if (a == null || a.length < 2) return;
        int[] buf = new int[a.length];
        m.incAllocations();
        sort(a, 0, a.length - 1, buf, m);
    }
    private static void sort(int[] a, int lo, int hi, int[] buf, Metrics m) {
        int n = hi - lo + 1;
        if (n <= CUTOFF) {
            insertion(a, lo, hi, m);
            return;
        }
        m.enterRecursion();
        int mid = (lo + hi) >>> 1;
        sort(a, lo, mid, buf, m);
        sort(a, mid + 1, hi, buf, m);

        m.incComparisons();
        if (a[mid] <= a[mid + 1]) {
            m.exitRecursion();
            return;
        }
        merge(a, lo, mid, hi, buf, m);
        m.exitRecursion();
    }
    private static void merge(int[] a, int lo, int mid, int hi, int[] buf, Metrics m) {
        System.arraycopy(a, lo, buf, lo, hi - lo + 1);
        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) { a[k] = buf[j++]; }
            else if (j > hi) { a[k] = buf[i++]; }
            else {
                m.incComparisons();
                if (buf[i] <= buf[j]) a[k] = buf[i++];
                else a[k] = buf[j++];
            }
        }
    }

    private static void insertion(int[] a, int lo, int hi, Metrics m) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= lo) {
                m.incComparisons();
                if (a[j] > key) { a[j + 1] = a[j]; j--; }
                else break;
            }
            a[j + 1] = key;
        }
    }
}
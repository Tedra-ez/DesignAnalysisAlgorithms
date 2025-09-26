package main.java;

import java.algorithms.*;
import java.util.Metrics;

public class Main {
    public static void main (String[] args) {
        Metrics m = new Metrics();
        int[] arr = {5, 2, 8, 1, 3};

        m.reset();
        MergeSort.sort(arr.clone(), m);
        System.out.println("MergeSort comparisons=" + m.getComparisons());

        m.reset();
        QuickSort.sort(arr.clone(), m);
        System.out.println("QuickSort comparisons=" + m.getComparisons());

        m.reset();
        int kth = SelectMom.select(arr.clone(), 2, m);
        System.out.println("Select result=" + kth);

        m.reset();
        ClosestPair.Point[] pts = {
                new ClosestPair.Point(0,0),
                new ClosestPair.Point(1,1),
                new ClosestPair.Point(2,2)
        };
        double d = ClosestPair.closestPair(pts, m);
        System.out.println("Closest Pair distance=" + d);
    }
}
package org.example;

import org.example.algorithms.*;
import org.example.util.Metrics;

import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Metrics m = new Metrics();
        Random rnd = new Random();

        int[] sizes = {100, 500, 1000, 5000};

        try (FileWriter writer = new FileWriter("results.csv")) {
            writer.write("Algorithm,n,timeNs,comparisons,allocations,maxDepth\n");

            for (int n : sizes) {
                int[] base = rnd.ints(n, 0, 1_000_000).toArray();

                // --- MergeSort ---
                m.reset();
                int[] a1 = base.clone();
                long t1 = System.nanoTime();
                MergeSort.sort(a1, m);
                long t2 = System.nanoTime();
                writer.write("MergeSort," + n + "," + (t2 - t1) + "," +
                        m.getComparisons() + "," + m.getAllocations() + "," + m.getMaxDepth() + "\n");

                // --- QuickSort ---
                m.reset();
                int[] a2 = base.clone();
                t1 = System.nanoTime();
                QuickSort.sort(a2, m);
                t2 = System.nanoTime();
                writer.write("QuickSort," + n + "," + (t2 - t1) + "," +
                        m.getComparisons() + "," + m.getAllocations() + "," + m.getMaxDepth() + "\n");

                // --- SelectMoM ---
                m.reset();
                int[] a3 = base.clone();
                int k = n / 2;
                t1 = System.nanoTime();
                int kth = SelectMom.select(a3, k, m);
                t2 = System.nanoTime();
                writer.write("SelectMoM," + n + "," + (t2 - t1) + "," +
                        m.getComparisons() + "," + m.getAllocations() + "," + m.getMaxDepth() + "\n");

                // --- ClosestPair ---
                m.reset();
                ClosestPair.Point[] pts = new ClosestPair.Point[n];
                for (int i = 0; i < n; i++) {
                    pts[i] = new ClosestPair.Point((int) (rnd.nextDouble()*1000), (int) (rnd.nextDouble()*1000));
                }
                t1 = System.nanoTime();
                double d = ClosestPair.closestPair(pts, m);
                t2 = System.nanoTime();
                writer.write("ClosestPair," + n + "," + (t2 - t1) + "," +
                        m.getComparisons() + "," + m.getAllocations() + "," + m.getMaxDepth() + "\n");
            }

            System.out.println("✅ Results written to results.csv");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
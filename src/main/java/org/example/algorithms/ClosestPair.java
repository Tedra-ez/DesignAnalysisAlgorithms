package org.example.algorithms;

import org.example.util.Metrics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;


public class ClosestPair {
    public static class Point {
        public final double x, y;
        public Point(double x, double y) { this.x = x; this.y = y; }
    }

    public static double closestPair(Point[] pts, Metrics m) {
        if (pts == null || pts.length < 2) return Double.POSITIVE_INFINITY;
        Arrays.sort(pts, Comparator.comparingDouble(p -> p.x));
        return closest(pts, 0, pts.length - 1, m);
    }

    private static double closest(Point[] pts, int lo, int hi, Metrics m) {
        if (hi - lo <= 3) return brute(pts, lo, hi, m);
        m.enterRecursion();
        int mid = (lo + hi) >>> 1;
        double d1 = closest(pts, lo, mid, m);
        double d2 = closest(pts, mid + 1, hi, m);
        double d = Math.min(d1, d2);
        d = Math.min(d, strip(pts, lo, hi, mid, d, m));
        m.exitRecursion();
        return d;
    }

    private static double brute(Point[] pts, int lo, int hi, Metrics m) {
        double best = Double.POSITIVE_INFINITY;
        for (int i = lo; i <= hi; i++) {
            for (int j = i + 1; j <= hi; j++) {
                m.incComparisons();
                double dx = pts[i].x - pts[j].x;
                double dy = pts[i].y - pts[j].y;
                double d  = Math.sqrt(dx*dx + dy*dy);
                if (d < best) best = d;
            }
        }
        return best;
    }

    private static double strip(Point[] pts, int lo, int hi, int mid, double d, Metrics m) {
        double midX = pts[mid].x;
        List<Point> strip = new ArrayList<>();
        for (int i = lo; i <= hi; i++) {
            if (Math.abs(pts[i].x - midX) < d) strip.add(pts[i]);
        }
        strip.sort(Comparator.comparingDouble(p -> p.y));
        for (int i = 0; i < strip.size(); i++) {
            for (int j = i + 1; j < strip.size() && (strip.get(j).y - strip.get(i).y) < d; j++) {
                m.incComparisons();
                double dx = strip.get(i).x - strip.get(j).x;
                double dy = strip.get(i).y - strip.get(j).y;
                double dist = Math.sqrt(dx*dx + dy*dy);
                if (dist < d) d = dist;
            }
        }
        return d;
    }
}
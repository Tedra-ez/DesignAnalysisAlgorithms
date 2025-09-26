import org.example.algorithms.ClosestPair;
import org.junit.jupiter.api.Test;
import org.example.util.Metrics;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClosestPairTest {
    @Test
    void testSimpleCase() {
        Metrics m = new Metrics();
        ClosestPair.Point[] pts = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(3, 4),
                new ClosestPair.Point(0, 1),
                new ClosestPair.Point(6, 8)
        };
        double result = ClosestPair.closestPair(pts, m);
        assertEquals(1.0, result, 1e-9); // (0,0) и (0,1)
    }
}
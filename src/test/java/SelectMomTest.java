import org.example.algorithms.SelectMom;
import org.example.util.Metrics;
import org.junit.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.Assert.assertEquals;

public class SelectMomTest {
    @Test
    public void testKthElement() {
        Metrics m = new Metrics();
        Random rnd = new Random();
        for (int n = 5; n <= 50; n++) {
            int[] arr = rnd.ints(n, -1000, 1000).toArray();
            int[] sorted = arr.clone();
            Arrays.sort(sorted);
            int k = n / 2;
            int kth = SelectMom.select(arr, k, m);
            assertEquals(sorted[k], kth);
        }
    }
}
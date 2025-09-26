import org.example.algorithms.QuickSort;
import org.example.util.Metrics;
import org.junit.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.Assert.assertArrayEquals;

public class QuickSortTest {
    @Test
    public void testRandomArrays() {
        Metrics m = new Metrics();
        Random rnd = new Random();
        for (int n = 1; n <= 100; n++) {
            int[] arr = rnd.ints(n, -1000, 1000).toArray();
            int[] expected = arr.clone();
            Arrays.sort(expected);
            QuickSort.sort(arr, m);
            assertArrayEquals(expected, arr);
        }
    }
}
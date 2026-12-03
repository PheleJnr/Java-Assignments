package arrayTask;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class TestTwoSum {
    @Test
    public void testTwoSum() {
        int[] numbers = {2, 7, 11, 15};
        int[] actual = TwoSum.twoSum(numbers, 9);

        assertArrayEquals(new int[]{0, 1}, actual);
    }
}

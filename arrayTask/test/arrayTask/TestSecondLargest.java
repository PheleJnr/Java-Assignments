package arrayTask;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestSecondLargest {
    @Test
    public void testSecondLargest() {
        int[] number = {4, 9, 2, 9, 7};
        int actual = SecondLargest.secondLargest(number);
        int expected = 7;
        assertEquals(actual, expected);

    }

    @Test
    public void testSecondLargest2() {
        int[] number = {5, 5, 5};
        int actual = SecondLargest.secondLargest(number);
        int expected = -1;
        assertEquals(actual, expected);
    }

    @Test
    public void testSecondLargest3() {
        int[] number = {1, 2};
        int actual = SecondLargest.secondLargest(number);
        int expected = 1;
        assertEquals(actual, expected);
    }

}

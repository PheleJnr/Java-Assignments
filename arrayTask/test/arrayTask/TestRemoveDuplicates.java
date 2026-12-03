package arrayTask;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestRemoveDuplicates {
    @Test
    public void testRemoveDuplicates() {
        int[] number = {1, 1, 2, 3, 3, 3, 4};
        int newLength = RemoveDuplicates.removeDuplicates(number);
        assertEquals(4, newLength);
        assertArrayEquals(new  int[]{1, 2, 3, 4}, Arrays.copyOf(number, 4));

    }
}

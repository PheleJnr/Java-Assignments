package arrayTask;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class TestRotation {
    @Test
    public void testRotation() {
        int[] array = {1, 2, 3, 4, 5, 6, 7};
        Rotation.rotate(array, 3);
        assertArrayEquals(new int[]{5,6,7,1,2,3,4}, array);

    }
}

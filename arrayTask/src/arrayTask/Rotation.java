package arrayTask;

public class Rotation {

    public static void rotate(int[] array, int steps) {
        if (array == null || array.length <= 1)
            return;

        int length = array.length;
        steps = steps % length;
        if (steps < 0) {
            steps += length;
        }
        if (steps == 0)
            return;

        reverse(array, 0, length -1);
        reverse(array, 0, steps - 1);
        reverse(array, steps, length - 1);

    }


    private static void reverse(int[] array, int start, int end) {
        while (start < end) {
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            start++;
            end--;
        }

    }
}

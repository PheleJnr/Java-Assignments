package arrayTask;

public class TwoSum {

    public static int[] twoSum(int[] numbers, int targetSum) {
        if  (numbers == null || numbers.length < 2) {
            return new int[]{-1, -1};
        }
        for (int firstIndex = 0; firstIndex < numbers.length; firstIndex++) {
            for (int secondIndex = firstIndex + 1; secondIndex < numbers.length; secondIndex++) {
                if  (numbers[firstIndex] + numbers[secondIndex] == targetSum) {
                    return new int[]{firstIndex, secondIndex};
                }
            }
        }
        return new int[]{-1, -1};
    }
}

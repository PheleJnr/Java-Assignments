package arrayTask;

public class SecondLargest {
    public static int secondLargest(int[] number) {
        if (number == null || number.length < 2) {
            return -1;
        }
        int firstNumber = -1;
        int secondNumber = -1;

        for (int count : number) {
            if (count > firstNumber) {
                secondNumber = firstNumber;
                firstNumber = count;

            } else if (count > secondNumber && count < firstNumber) {
                secondNumber = count;
            }
        }

        return secondNumber;

    }
}











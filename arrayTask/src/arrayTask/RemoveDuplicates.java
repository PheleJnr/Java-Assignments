package arrayTask;

public class RemoveDuplicates {
    public static int removeDuplicates(int[] number) {
        if (number == null || number.length == 0)
            return 0;

        int Index = 1;
        for (int count = 1; count < number.length; count++) {
            if (number[count] != number[Index - 1]) {
                number[Index] = number[count];
                Index++;
            }
        }
        return Index;
    }
}

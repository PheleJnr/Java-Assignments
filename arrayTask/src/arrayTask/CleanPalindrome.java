package arrayTask;

public class CleanPalindrome {
    public static boolean isCleanPalindrome(String word) {
        if (word == null) {
            return false;
        }

        int left = 0;
        int right = word.length() - 1;

        while (left < right) {
            char leftChar = word.charAt(left);
            char rightChar = word.charAt(right);

            if (!Character.isLetter(leftChar)) {
                left++;

            } else if (!Character.isLetter(rightChar)) {
                right--;

            } else {
                if (Character.toLowerCase(leftChar) != Character.toLowerCase(rightChar)) {
                    return false;
                }
                left++;
                right--;
            }
        }

        return true;
    }
}
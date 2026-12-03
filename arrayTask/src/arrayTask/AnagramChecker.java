package arrayTask;

public class AnagramChecker {

    public static boolean isAnagram(String firstWord, String secondWord) {
        if (firstWord == null || secondWord == null || firstWord.length() != secondWord.length()) {
            return false;
        }

        int[] count = new int[26];

        for (int index = 0; index < firstWord.length(); index++) {
            count[firstWord.charAt(index) - 'a']++;
            count[secondWord.charAt(index) - 'a']--;
        }
        for (int index = 0; index < count.length; index++) {
            if (count[index] != 0)
                return false;
        }
        return true;
    }

}

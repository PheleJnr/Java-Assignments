package arrayTask;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestCleanPalindrome {
    @Test
    public void testCleanPalindrome() {
        assertTrue(CleanPalindrome.isCleanPalindrome("A man, a plan, a canal: Panama!"));
    }

    @Test
    public void testNotACleanPalindrome() {
        assertFalse(CleanPalindrome.isCleanPalindrome("race a car"));
    }

    @Test
    public void testForAnEmptyString() {
        assertTrue(CleanPalindrome.isCleanPalindrome(""));
    }
}

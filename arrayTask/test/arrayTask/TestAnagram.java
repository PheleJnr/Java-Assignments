package arrayTask;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestAnagram {
    @Test
    public void testThatItIsAnAnagram() {
        assertTrue(AnagramChecker.isAnagram("listen", "silent"));
    }

    @Test
    public void testThatItIsNotAnAnagram() {
        assertFalse(AnagramChecker.isAnagram("rat", "car"));
    }

    @Test
    public void testThatSameLettersDifferentCounts_returnsFalse() {
        assertFalse(AnagramChecker.isAnagram("aab", "abb"));
    }
}

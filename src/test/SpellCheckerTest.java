package test;

import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

    @Test
    void test() {
        // fail("Not yet implemented");

        //1. create the object to be tested
        SpellChecker checker = new SpellChecker();

        //2. Call the method being tested
        int words = checker.getNumberOfWords();

        //3. USe assertions to validate
        assertEquals(0, words);
    }

    @Test
    public void getExistingWords() {
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");

        assertEquals(1, checker.getNumberOfWords);

    }

    @Test
    public void CorrectlySpelled() {
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");

        assertTrue(checker.isCorrecltySpelled("cat"));

    }

    @Test
    public void testIncorrectlySpelledWord() {
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        assertFalse(checker.isCorrecltySpelled("cta"));
    }

    @Test
    public void ignoreCase() {
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        assertTrue(checker.isCorrecltySpelled("CaT"));
    }

    @Test
    public void testSuggestionForCorrectWord() {
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        assertEquals("cat", checker.suggest("cat"));
    }

    @Test
    public void testRemoveWord() {
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        checker.removeWord("cat");
        assertEquals(0, checker.getNumberOfWords());
    }

    @Test
    public void testClearAllWords() {
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        checker.addWord("dog");
        checker.clear();
        assertEquals(0, checker.getNumberOfWords());
    }

    @Test
    public void synonymWords() {
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");

        assertEquals(1, words("bat"));
    }

    @Test
    public void wordIsPlural() {
        SpellChecker checker = new SpellChecker();
        checker.addWord("cats");

        assertEquals(1, checker.wordIsPlural);

    }
}

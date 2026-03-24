package com.stringutility.utils;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive test suite for StringUtils class.
 */
class StringUtilsTest {

    @Nested
    @DisplayName("reverseString() method tests")
    class ReverseStringTests {

        @Test
        @DisplayName("Should reverse normal string")
        void testReverseString_Normal() {
            assertEquals("cba", StringUtils.reverseString("abc"));
            assertEquals("!dlrow ,olleH", StringUtils.reverseString("Hello, world!"));
        }

        @Test
        @DisplayName("Should return empty string when input is empty")
        void testReverseString_Empty() {
            assertEquals("", StringUtils.reverseString(""));
        }

        @Test
        @DisplayName("Should return null when input is null")
        void testReverseString_Null() {
            assertNull(StringUtils.reverseString(null));
        }

        @Test
        @DisplayName("Should handle special characters")
        void testReverseString_SpecialCharacters() {
            assertEquals("@#%", StringUtils.reverseString("%#@"));
        }
    }

    @Nested
    @DisplayName("isPalindrome() method tests")
    class IsPalindromeTests {

        @ParameterizedTest
        @ValueSource(strings = {"racecar", "madam", "level", "A man, a plan, a canal: Panama"})
        @DisplayName("Should return true for palindromes")
        void testIsPalindrome_True(String candidate) {
            assertTrue(StringUtils.isPalindrome(candidate));
        }

        @ParameterizedTest
        @ValueSource(strings = {"hello", "world", "java"})
        @DisplayName("Should return false for non-palindromes")
        void testIsPalindrome_False(String candidate) {
            assertFalse(StringUtils.isPalindrome(candidate));
        }

        @ParameterizedTest
        @NullAndEmptySource
        @DisplayName("Should return false for null or empty input")
        void testIsPalindrome_NullAndEmpty(String input) {
            assertFalse(StringUtils.isPalindrome(input));
        }
    }

    @Nested
    @DisplayName("countVowels() method tests")
    class CountVowelsTests {

        @ParameterizedTest
        @CsvSource({
                "hello, 2",
                "AEIOU, 5",
                "bcdfg, 0",
                "Hello World!, 3"
        })
        @DisplayName("Should count vowels correctly")
        void testCountVowels(String input, int expected) {
            assertEquals(expected, StringUtils.countVowels(input));
        }

        @Test
        @DisplayName("Should return 0 for null input")
        void testCountVowels_Null() {
            assertEquals(0, StringUtils.countVowels(null));
        }
    }

    @Nested
    @DisplayName("longestWord() method tests")
    class LongestWordTests {

        @Test
        @DisplayName("Should find longest word in normal sentence")
        void testLongestWord_Normal() {
            assertEquals("jumped",
                    StringUtils.longestWord("The quick brown fox jumped over the lazy dog"));
        }

        @Test
        @DisplayName("Should handle punctuation")
        void testLongestWord_WithPunctuation() {
            assertEquals("Hello",
                    StringUtils.longestWord("Hello, world! How are you?"));
        }

        @Test
        @DisplayName("Should return empty string for null input")
        void testLongestWord_Null() {
            assertEquals("", StringUtils.longestWord(null));
        }
    }
}
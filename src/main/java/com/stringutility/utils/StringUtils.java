package com.stringutility.utils;

import java.util.Arrays;
import java.util.Comparator;

/**
 * A utility class providing various string manipulation methods.
 * All methods are thread-safe and handle null inputs gracefully.
 */
public class StringUtils {

    private static final String VOWELS = "AEIOUaeiou";

    private StringUtils() {
        throw new AssertionError("Utility class - cannot instantiate");
    }

    /**
     * Reverses a given string.
     *
     * @param s the input string (can be null)
     * @return the reversed string, or null if input is null
     */
    public static String reverseString(String s) {
        if (s == null) {
            return null;
        }
        return new StringBuilder(s).reverse().toString();
    }

    /**
     * Checks if a string is a palindrome (reads the same forwards and backwards).
     * Ignores case, spaces, and punctuation.
     *
     * @param s the input string (can be null)
     * @return true if the string is a palindrome, false otherwise
     */
    public static boolean isPalindrome(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }

        // Remove non-alphanumeric characters and convert to lowercase
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        if (cleaned.isEmpty()) {
            return false;
        }

        int left = 0;
        int right = cleaned.length() - 1;

        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    /**
     * Counts the number of vowels in a string.
     *
     * @param s the input string (can be null)
     * @return the number of vowels, or 0 if input is null
     */
    public static int countVowels(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int count = 0;
        for (char c : s.toCharArray()) {
            if (VOWELS.indexOf(c) != -1) {
                count++;
            }
        }

        return count;
    }

    /**
     * Finds the longest word in a sentence.
     * If multiple words have the same maximum length, returns the first one.
     *
     * @param sentence the input sentence (can be null)
     * @return the longest word, or empty string if input is null/empty
     */
    public static String longestWord(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return "";
        }

        // Split on whitespace and punctuation
        String[] words = sentence.split("[\\s.,!?;:()\\[\\]{}]+");

        return Arrays.stream(words)
                .filter(word -> !word.isEmpty())
                .max(Comparator.comparingInt(String::length))
                .orElse("");
    }
}
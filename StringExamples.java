
// string examples to demonstrate various string methods in Java

import java.util.stream.Stream;

public class StringExamples {
    public static void main(String[] args) {
        /*
         * reverseString("Hello, World!");
         * System.out.println(isPalindrome("madam"));
         * System.out.println(isPalindrome("hello"));
         * reverseWords("This is test on reversWords -- Hello World");
         * reverseStringStreamJava8("Stream approach to reverse string");
         * trimStringandStripString("Hello,  World!   ");
         * Stringwordorderreverse("apple banana orange grape", " ");
         * removeCharacter("Hello, World!", 'o');
         * frequencyOfCharacters("Hello, World!");
         * countCharacterOccurrences("Hello, World!", 'o');
         * mostFrequentCharacter("This is a test string to find the most frequent character, ignoring white space."
         * );
         * countCharacterOccurrencesStreamJava8("Hello, World!", 'o');
         * firstNonRepeatedCharacter("swiss");
         * countVowelsAndConsonants("Hello, World!");
         * lengthOfLongestSubstring("abcabcbb");
         */
        longestSubstringWithoutRepeating("pwwkew");
        longestKUniqueCharactersSubstring("araaci", 3);
        removeDuplicates("programming");

    }

    // write a program to Repeatedly Remove Duplicates from a string.
    public static String removeDuplicates(String str) {
        StringBuilder sb = new StringBuilder();
        java.util.Set<Character> seen = new java.util.HashSet<>();
        for (char c : str.toCharArray()) {
            if (!seen.contains(c)) {
                seen.add(c);
                sb.append(c);
            }
        }
        String result = sb.toString();
        System.out.println("String after removing duplicates: " + result);
        return result;
    }

    // 15. Longest K Unique Characters Substring.
    public static String longestKUniqueCharactersSubstring(String s, int k) {
        int n = s.length();
        int ans = 0;
        String longestSubstring = "";
        java.util.Map<Character, Integer> map = new java.util.HashMap<>();
        for (int j = 0, i = 0; j < n; j++) {
            map.put(s.charAt(j), map.getOrDefault(s.charAt(j), 0) + 1);
            while (map.size() > k) {
                char leftChar = s.charAt(i);
                map.put(leftChar, map.get(leftChar) - 1);
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }
                i++;
            }
            if (ans < j - i + 1) {
                ans = j - i + 1;
                longestSubstring = s.substring(i, j + 1);
            }
        }
        System.out.println("Longest substring with at most " + k + " unique characters: " + longestSubstring);
        return longestSubstring;
    }

    // 12. Count occurrences of a specific character in a string using a loop.
    public static int countCharacterOccurrences(String str, char target) {
        int count = 0;
        for (char c : str.toCharArray()) {
            if (c == target) {
                count++;
            }
        }
        System.out.println("Character '" + target + "' appears " + count + " times in the string.");
        return count;
    }

    // 13. Count character occurrences using the Java 8 Stream API and the filter
    // method.
    public static long countCharacterOccurrencesStreamJava8(String str, char target) {
        long count = str.chars().filter(c -> c == target).count();
        System.out.println("Character '" + target + "' appears " + count + " times in the string (using Stream API).");
        return count;
    }

    // Find the most frequent character in a string, ignoring white space. In case
    // of a tie, return the character that appears first in the string.
    public static char mostFrequentCharacter(String str) {
        int[] freq = new int[256]; // assuming ASCII character set
        for (char c : str.toCharArray()) {
            if (!Character.isWhitespace(c)) {
                freq[c]++;
            }
        }
        char mostFrequentchar = 0;
        int maxFreq = 0;
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                mostFrequentchar = (char) i;
            }
        }
        System.out.println("Most frequent character (ignoring white space): '" + mostFrequentchar + "' appears "
                + maxFreq + " times.");
        return mostFrequentchar;
    }

    // Find the first non-repeated character in a string.
    public static char firstNonRepeatedCharacter(String str) {
        int[] freq = new int[256]; // assuming ASCII character set
        for (char c : str.toCharArray()) {
            freq[c]++;
        }
        for (char c : str.toCharArray()) {
            if (freq[c] == 1) {
                return c;
            }
        }
        return 0; // No non-repeated character found
    }

    // 16. Count the number of vowels and consonants in a given string, ignoring
    // non-alphabetic characters.
    public static void countVowelsAndConsonants(String str) {
        int vowelCount = 0;
        int consonantCount = 0;
        for (char c : str.toCharArray()) {
            if (Character.isLetter(c)) {
                char lowerC = Character.toLowerCase(c);
                if (lowerC == 'a' || lowerC == 'e' || lowerC == 'i' || lowerC == 'o' || lowerC == 'u') {
                    vowelCount++;
                } else {
                    consonantCount++;
                }
            }
        }
        System.out.println("Number of vowels: " + vowelCount);
        System.out.println("Number of consonants: " + consonantCount);
    }

    // Count the frequency of every single character in a string, including special
    // characters.
    public static void frequencyOfCharacters(String str) {
        int[] freq = new int[256]; // assuming ASCII character set
        for (char c : str.toCharArray()) {
            freq[c]++;
        }
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println((char) i + " appears " + freq[i] + " times");
            }
        }
    }

    // Split a string based on a delimiter (like a comma) and determine the
    // resulting array length. and also reverse the order of the words in the string
    // and return the reversed string as well as the number of words in the string.
    // and also print the reversed string
    public static String Stringwordorderreverse(String str, String delimiter) {
        String[] parts = str.split(delimiter);
        System.out.println("Splitting string: " + str + " with delimiter: " + delimiter);
        System.out.println("Number of parts: " + parts.length);
        int left = 0;
        int right = parts.length - 1;
        while (left < right) {
            String temp = parts[left];
            parts[left] = parts[right];
            parts[right] = temp;
            left++;
            right--;
        }
        System.out.println("Reversed parts: " + String.join(delimiter, parts)); // change the logic to add delimiter
                                                                                // between the parts instead of space
                                                                                // and also remove the square brackets
                                                                                // from the output

        return "Number of parts: " + parts.length;
    }

    // Remove all occurrences of a specific target character from a string
    public static String removeCharacter(String str, char target) {
        System.out.println("Original string: " + str + " and target character to remove is: " + target);
        str = str.replace(String.valueOf(target), "");
        System.out.println("String after removing target character: " + str);
        return str;
    }

    // Remove leading and trailing white space from a string (and understand the //
    // difference between trim() and Java 11's strip()
    public static String trimStringandStripString(String str) {
        String trimmed = str.trim();
        String stripped = str.strip();
        System.out.println(trimmed);
        System.out.println(stripped);
        return "value of stripped: " + stripped + " and value of trimmed: " + trimmed;
    }

    // Reverse the letters inside a word using a Java 8 stream approach.
    public static String reverseStringStreamJava8(String str) {
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println(reversed);
        return reversed;
    }

    // Reverse a string without using built-in methods like reverse().
    public static String reverseString(String str) {
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        System.out.println(new String(chars));
        return new String(chars);
    }

    // Check if a string is a palindrome (reads the same backward as forward).
    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Reverse each word in a sentence while preserving word order and white space.
    public static String reverseWords(String sentence) {
        String[] words = sentence.split(" ");
        StringBuilder reversedSentence = new StringBuilder();
        for (String word : words) {
            StringBuilder reversedWord = new StringBuilder(word);
            reversedSentence.append(reversedWord.reverse().toString()).append(" ");
        }
        System.out.println(reversedSentence.toString().trim());
        return reversedSentence.toString().trim();
    }

    // Length of Longest Substring Without Repeating Characters.
    public static int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int ans = 0;
        java.util.Map<Character, Integer> map = new java.util.HashMap<>();
        for (int j = 0, i = 0; j < n; j++) {
            if (map.containsKey(s.charAt(j))) {
                i = Math.max(map.get(s.charAt(j)), i);
            }
            ans = Math.max(ans, j - i + 1);
            map.put(s.charAt(j), j + 1);
        }
        System.out.println("Length of longest substring without repeating characters: " + ans);
        return ans;
    }

    // write a program to identify the longest substring without repeating
    // characters
    public static String longestSubstringWithoutRepeating(String s) {
        int n = s.length();
        int ans = 0;
        String longestSubstring = "";
        java.util.Map<Character, Integer> map = new java.util.HashMap<>();
        for (int j = 0, i = 0; j < n; j++) {
            if (map.containsKey(s.charAt(j))) {
                i = Math.max(map.get(s.charAt(j)), i);
            }
            if (ans < j - i + 1) {
                ans = j - i + 1;
                longestSubstring = s.substring(i, j + 1);
            }
            map.put(s.charAt(j), j + 1);
        }
        System.out.println("Longest substring without repeating characters: " + longestSubstring);
        return longestSubstring;
    }
}
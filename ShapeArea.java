// String operations: pangram, frequent char, anagram, permutations
import java.util.*;

public class StringPrograms {

    // --- Pangram check: contains every letter a-z ---
    static boolean isPangram(String s) {
        boolean[] seen = new boolean[26];
        for (char c : s.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z')
                seen[c - 'a'] = true;
        }
        for (boolean b : seen) if (!b) return false;
        return true;
    }

    // --- Most frequent character ---
    static char mostFrequent(String s) {
        int[] freq = new int[256];
        for (char c : s.toCharArray()) freq[c]++;
        char maxChar = s.charAt(0);
        for (char c : s.toCharArray())
            if (freq[c] > freq[maxChar]) maxChar = c;
        return maxChar;
    }

    // --- Anagram check: same characters different order ---
    static boolean isAnagram(String a, String b) {
        char[] ac = a.toLowerCase().toCharArray();
        char[] bc = b.toLowerCase().toCharArray();
        Arrays.sort(ac);
        Arrays.sort(bc);
        return Arrays.equals(ac, bc);
    }

    // --- All permutations of a string ---
    static void permutations(String str, String result) {
        if (str.isEmpty()) {
            System.out.print(result + " ");
            return;
        }
        for (int i = 0; i < str.length(); i++) {
            char c  = str.charAt(i);
            String remaining = str.substring(0, i) + str.substring(i + 1);
            permutations(remaining, result + c);
        }
    }

    public static void main(String[] args) {
        // Pangram
        String s1 = "The quick brown fox jumps over the lazy dog";
        System.out.println("Pangram: " + isPangram(s1));

        // Most frequent
        String s2 = "programming";
        System.out.println("Most frequent in '" + s2 + "': " + mostFrequent(s2));

        // Anagram
        System.out.println("CAT and ACT anagram: " + isAnagram("CAT", "ACT"));
        System.out.println("CAT and DOG anagram: " + isAnagram("CAT", "DOG"));

        // Permutations
        System.out.print("Permutations of ABC: ");
        permutations("ABC", "");
    }
}
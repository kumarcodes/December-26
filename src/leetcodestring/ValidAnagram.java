package leetcodestring;

import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {
    public static void main(String[] args) {
        String str1 = "madam";
        String str2 = "damam";
        boolean isAnagram = anagramChecker(str1, str2);
        System.out.println(isAnagram);
    }

    private static boolean anagramChecker(String str1, String str2) {
        if (str1.length() != str2.length())
            return false;
        Map<Character, Integer> countMap1 = new HashMap<>();
        Map<Character, Integer> countMap2 = new HashMap<>();
        for (int i = 0; i < str1.length(); i++) {
            char c1 = str1.charAt(i);
            char c2 = str2.charAt(i);
            countMap1.put(c1, countMap1.getOrDefault(c1, 0) + 1);
            countMap2.put(c2, countMap2.getOrDefault(c2, 0) + 1);
        }
        return countMap1.equals(countMap2);
    }
}

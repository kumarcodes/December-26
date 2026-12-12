package leetcodestring;

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {
    public static void main(String[] args) {
        String str = "MCMXCIV";
        int result = calculateIntegerValue(str);
        System.out.println(result);
    }

    private static int calculateIntegerValue(String str) {
        Map<Character, Integer> map = new HashMap<>();
        int result = 0;
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        for (int i = 0; i < str.length(); i++) {
            int current = map.get(str.charAt(i));
            if (i > 0 && current > map.get(str.charAt(i - 1))) {
                int previous = map.get(str.charAt(i - 1));
                result = result + current - 2 * previous;
            } else
                result += map.get(str.charAt(i));
        }
        return result;
    }
}

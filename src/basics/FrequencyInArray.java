package basics;

import java.util.HashMap;
import java.util.Map;

public class FrequencyInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 2, 3, 5, 6, 7, 0, 7};
        Map<Integer, Integer> countMap = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            countMap.put(arr[i], countMap.getOrDefault(arr[i], 0) + 1);
        }
        System.out.println(countMap);
    }
}

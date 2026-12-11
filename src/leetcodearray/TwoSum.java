package leetcodearray;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {2, 5, 6, 8, 11};
        int target = 14;
        findTwoSumBruteForce(arr, target);
        findTwoSumHashing(arr, target);
        findTwoSumTwoPointer(arr, target);
    }

    private static void findTwoSumTwoPointer(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            if (arr[left] + arr[right] < target) {
                left++;
            }
            if (arr[left] + arr[right] > target) {
                right--;
            }
            if (arr[left] + arr[right] == target) {
                System.out.println(left + "," + right);
                break;
            }
        }
    }

    private static void findTwoSumHashing(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int compliment = target - arr[i];
            if (map.containsKey(compliment)) {
                System.out.println(map.get(compliment) + "," + i);
            } else {
                map.put(arr[i], i);
            }
        }
    }

    public static void findTwoSumBruteForce(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] == complement) {
                    System.out.println(i + "," + j);
                    break;
                }
            }
        }
    }
}

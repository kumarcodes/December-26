package basics;

import java.util.HashSet;
import java.util.Set;

public class DuplicateInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 2, 3, 5, 6, 7, 0, 7};
        Set<Integer> integerSet = new HashSet<>();
        for (int i : arr) {
            if(!integerSet.add(i)){
                System.out.println(i);
            }
        }
    }
}

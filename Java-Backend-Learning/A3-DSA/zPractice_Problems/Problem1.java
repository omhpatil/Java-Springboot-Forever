package DSA.zPractice_Problems;

// Find duplicate elements in an array using Hashset

import java.util.HashSet;

public class Problem1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1};
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (!set.contains(num)) {
                set.add(num);
            } else {
                duplicates.add(num);
            }
        }

        System.out.println(duplicates);
    }
}

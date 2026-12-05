package arrays.easy;

import java.util.Arrays;

public class TwoSum {

    public static void main(String[] args) {
        int[] arr = {1, 2, 7, 9, 11, 13, 15};
        System.out.println(Arrays.toString(arr));

        int target = 15;

        // Check each unique pair of elements for the target sum.
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("{ " + i + " " + j + " }");
                }
            }
        }
    }
}

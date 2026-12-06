package arrays.easy;

import java.util.Arrays;

public class TwoSum {

    public static void main(String[] args) {
        int[] arr = {1, 2, 7, 9, 11, 13, 15};
        System.out.println(Arrays.toString(arr));

        int target = 15;

        // Check each unique pair of elements for the target sum.
//        for (int i = 0; i < arr.length - 1; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] + arr[j] == target) {
//                    System.out.println("{ " + i + " " + j + " }");
//                }
//            }
//        }


        // Sorts arr in place; the printed indexes refer to this sorted array,
        // not to the elements' original positions.
        // Finds one matching pair; total time complexity is O(n log n).
        Arrays.sort(arr);
        int left = 0;
        int right = arr.length - 1;

        while(left < right) {

            int sum = arr[left] + arr[right];

            if(sum == target) {
                System.out.println("{ " + left + " " + right + " }");
                break;
            } else if(sum < target) left++;
            else right--;

        }
    }
}

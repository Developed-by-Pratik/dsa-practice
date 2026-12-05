package arrays.easyBasic;

import java.util.Arrays;

public class ReverseArrayByK {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        int k = 24;
        // Normalize k so it works even when k is larger than the array.
        k = k % arr.length;

        int lastIndex = arr.length - 1;

        System.out.println("Original array: " + Arrays.toString(arr));

        // Reverse the entire array.
        reverse(arr, 0, lastIndex);
        System.out.println("After reversing the entire array: " + Arrays.toString(arr));

        // Reverse the first k elements.
        reverse(arr, 0, k - 1);
        System.out.println("After reversing the first K:" + k + " elements: " + Arrays.toString(arr));

        // Reverse the remaining elements.
        reverse(arr, k, lastIndex);
        System.out.println("After rotating right by " + k + ": " + Arrays.toString(arr));
    }

    private static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}

package arrays.easyBasic;

import java.util.Arrays;

public class ReverseArray {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70};

        System.out.println("Original array: " + Arrays.toString(arr));

        reverse(arr, 0, arr.length - 1);

        System.out.println("Reversed array: " + Arrays.toString(arr));
    }

    static void reverse(int[] arr, int left, int right) {
        // Swap outer elements until all pairs meet in the middle.
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }
}

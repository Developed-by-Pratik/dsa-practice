package Leetcode.arrays;
public class RotateArraybyK {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        printArray(arr, "Original Array : ");

        if (arr.length > 0) {
            k %= arr.length;
            reverse(arr, 0, arr.length - 1);
            reverse(arr, 0, k - 1);
            reverse(arr, k, arr.length - 1);
        }

        printArray(arr, "Rotated Array : ");
    }

    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    static void printArray(int[] arr, String label) {
        System.out.print(label);
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
}

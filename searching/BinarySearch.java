package searching;

import java.util.Arrays;

public class BinarySearch {

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target = 11;
        int index = search(numbers, target);

        System.out.println("Array: " + Arrays.toString(numbers));

        if (index != -1) {
            System.out.println("Found " + target + " at index " + index);
        } else {
            System.out.println("Not found: " + target);
        }
    }

    // The array must be sorted before using binary search.
    public static int search(int[] numbers, int target) {
        if (numbers == null) {
            return -1;
        }

        int left = 0;
        int right = numbers.length - 1;

        while (left <= right) {
            int middle = left + (right - left) / 2;

            if (target == numbers[middle]) {
                return middle;
            }

            if (target < numbers[middle]) {
                right = middle - 1;
            } else {
                left = middle + 1;
            }
        }

        return -1;
    }
}

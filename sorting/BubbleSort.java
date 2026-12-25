package sorting;

import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] numbers = {10, 23, 65, 4, 99, 43, 89};

        System.out.println("Original array: " + Arrays.toString(numbers));

        bubbleSort(numbers);

        System.out.println("Sorted array: " + Arrays.toString(numbers));
    }

    /**
     * Sorts an array in ascending order using the bubble sort algorithm.
     * <p>
     * Each pass places the largest unsorted value at the end of the array.
     * The number of comparisons decreases after each pass, and sorting stops
     * early when no swaps are required.
     *
     * @param numbers the array to sort
     */
    public static void bubbleSort(int[] numbers) {
        // Each pass moves the largest remaining value to the end of the array.
        for (int pass = 0; pass < numbers.length - 1; pass++) {
            boolean swappedInPass = false;

            // Ignore the already sorted values at the end of the array.
            for (int index = 0; index < numbers.length - 1 - pass; index++) {
                if (numbers[index] > numbers[index + 1]) {
                    swap(numbers, index, index + 1);
                    swappedInPass = true;
                }
            }

            // If no values changed place, the array is already sorted.
            if (!swappedInPass) {
                break;
            }
        }
    }

    private static void swap(int[] numbers, int firstIndex, int secondIndex) {
        int firstValue = numbers[firstIndex];
        numbers[firstIndex] = numbers[secondIndex];
        numbers[secondIndex] = firstValue;
    }
}

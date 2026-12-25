package sorting;

import java.util.Arrays;

public class InsertionSort {
    public static void main(String[] args) {
        int[] numbers = {10, 23, 65, 4, 99, 43, 89};

        System.out.println("Original array:");
        System.out.println(Arrays.toString(numbers));

        insertionSort(numbers);

        System.out.println("\nSorted array:");
        System.out.println(Arrays.toString(numbers));
    }

    /**
     * Sorts an array in ascending order using the insertion sort algorithm.
     * <p>
     * Each value from the unsorted portion is inserted into its correct
     * position within the sorted portion. Larger values are shifted right
     * until the correct position is found.
     *
     * @param numbers the array to sort
     */
    public static void insertionSort(int[] numbers) {
        // Start from index 1 because a single value is already sorted.
        for (int unsortedIndex = 1; unsortedIndex < numbers.length; unsortedIndex++) {
            int valueToInsert = numbers[unsortedIndex];
            int sortedIndex = unsortedIndex - 1;

            // Shift larger sorted values one position to the right.
            while (sortedIndex >= 0 && numbers[sortedIndex] > valueToInsert) {
                numbers[sortedIndex + 1] = numbers[sortedIndex];
                sortedIndex--;
            }

            // Insert the value at its correct position.
            numbers[sortedIndex + 1] = valueToInsert;
        }
    }

}

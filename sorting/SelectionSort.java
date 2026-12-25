package sorting;

import java.util.Arrays;

public class SelectionSort {

    public static void main(String[] args) {
        int[] numbers = {10, 23, 65, 4, 99, 43, 89};

        System.out.println("Original array:");
        System.out.println(Arrays.toString(numbers));

        selectionSort(numbers);

        System.out.println("\nSorted array:");
        System.out.println(Arrays.toString(numbers));
    }

    /**
     * Sorts an array in ascending order using the selection sort algorithm.
     * <p>
     * In each pass, the smallest value in the unsorted portion is selected
     * and moved to the next position in the sorted portion.
     *
     * @param numbers the array to sort
     */
    public static void selectionSort(int[] numbers) {
        for (int sortedPosition = 0; sortedPosition < numbers.length - 1; sortedPosition++) {
            int minimumIndex = sortedPosition;

            // Find the index of the smallest value in the unsorted portion.
            for (int index = sortedPosition + 1; index < numbers.length; index++) {
                if (numbers[index] < numbers[minimumIndex]) {
                    minimumIndex = index;
                }
            }

            // Move the minimum value into the sorted portion.
            swap(numbers, sortedPosition, minimumIndex);
        }
    }

    private static void swap(int[] numbers, int firstIndex, int secondIndex) {
        int firstValue = numbers[firstIndex];
        numbers[firstIndex] = numbers[secondIndex];
        numbers[secondIndex] = firstValue;
    }
}

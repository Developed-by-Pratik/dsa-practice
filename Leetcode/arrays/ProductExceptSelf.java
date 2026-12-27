package Leetcode.arrays;

import java.util.Arrays;

/**
 * For each index, return the product of every number except the one at that index.
 * The brute-force approach multiplies the other elements separately for each index.
 * The optimized approach combines prefix and suffix products for every index.
 */
public class ProductExceptSelf {
    public static void main(String[] args) {
        int[] numbers = new int[]{2, 3, 5, 6};
        // int[] numbers = new int[]{-1, 1, 0, -3, 3};

        System.out.println("Original array:\n" + Arrays.toString(numbers));

        int[] bruteForceProducts = productExceptSelfBruteForce(numbers);
        System.out.println("Brute-force result:\n" + Arrays.toString(bruteForceProducts));

        int[] optimizedProducts = productExceptSelfOptimized(numbers);
        System.out.println("Optimized result:\n" + Arrays.toString(optimizedProducts));
    }

    // For each index, multiply all elements except the element at that index.
    // Time: O(n^2); space: O(n) for the result array.
    public static int[] productExceptSelfBruteForce(int[] numbers) {
        int length = numbers.length;
        int[] products = new int[length];

        for (int currentIndex = 0; currentIndex < length; currentIndex++) {
            int product = 1;

            // Skip the current index so its value is excluded from the product.
            for (int otherIndex = 0; otherIndex < length; otherIndex++) {
                if (currentIndex != otherIndex) {
                    product *= numbers[otherIndex];
                }
            }

            products[currentIndex] = product;
        }

        return products;
    }

    // Precompute products to the left and right of every index, then combine them.
    // Time: O(n); space: O(n) for the prefix, suffix, and result arrays.
    public static int[] productExceptSelfOptimized(int[] numbers) {
        int length = numbers.length;
        if (length == 0) {
            return new int[0];
        }

        int[] products = new int[length];

        // Store the product of all elements to the left of each index.
        int[] prefixProducts = new int[length];
        prefixProducts[0] = 1;

        for (int currentIndex = 1; currentIndex < length; currentIndex++) {
            prefixProducts[currentIndex] =
                    prefixProducts[currentIndex - 1] * numbers[currentIndex - 1];
        }

        // Store the product of all elements to the right of each index.
        int[] suffixProducts = new int[length];
        suffixProducts[length - 1] = 1;

        for (int currentIndex = length - 2; currentIndex >= 0; currentIndex--) {
            suffixProducts[currentIndex] =
                    suffixProducts[currentIndex + 1] * numbers[currentIndex + 1];
        }

        // Multiply the prefix and suffix products to exclude the current element.
        for (int currentIndex = 0; currentIndex < length; currentIndex++) {
            products[currentIndex] =
                    prefixProducts[currentIndex] * suffixProducts[currentIndex];
        }

        return products;
    }
}

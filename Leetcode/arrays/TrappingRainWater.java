package Leetcode.arrays;

import java.util.Arrays;

/**
 * Trapping Rain Water: for each bar, trapped water is
 * min(tallest bar on the left, tallest bar on the right) - bar height.
 *
 * The brute-force method scans both sides for every bar (O(n^2) time, O(1) space).
 * The optimized method precomputes left and right maximum heights (O(n) time, O(n) space).
 */
public class TrappingRainWater {
    public static void main(String[] args) {
        int[] heights = new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        // int[] heights = new int[]{4, 2, 0, 3, 2, 5};

        System.out.println("Original Array:\n" + Arrays.toString(heights));
        // int totalTrappedWater = trapRainWaterBruteForce(heights);
        int totalTrappedWater = trapRainWaterOptimized(heights);
        System.out.println("\nTrapped water: " + totalTrappedWater);
    }

    // Brute force: calculate trapped water separately for every index.
    public static int trapRainWaterBruteForce(int[] heights) {
        int length = heights.length;
        int totalTrappedWater = 0;

        for (int currentIndex = 0; currentIndex < length; currentIndex++) {
            // Water level at an index is limited by the shorter of its two boundary walls.
            int leftMaxHeight = 0;
            int rightMaxHeight = 0;

            // Find the tallest bar on the left side of the current index.
            for (int leftIndex = 0; leftIndex < currentIndex; leftIndex++) {
                leftMaxHeight = Math.max(leftMaxHeight, heights[leftIndex]);
            }

            // Find the tallest bar on the right side of the current index.
            for (int rightIndex = currentIndex + 1; rightIndex < length; rightIndex++) {
                rightMaxHeight = Math.max(rightMaxHeight, heights[rightIndex]);
            }

            // Formula: min(leftMax, rightMax) - currentHeight.
            // Math.max prevents negative water when the current bar is taller than a boundary.
            int waterAtCurrentIndex = Math.max(
                    0,
                    Math.min(leftMaxHeight, rightMaxHeight) - heights[currentIndex]
            );

            totalTrappedWater += waterAtCurrentIndex;
        }

        // Time: O(n^2), because two side scans run for every index.
        // Space: O(1), because no additional array is used.
        return totalTrappedWater;
    }

    // Precompute the tallest bar to each side so each index can be processed in O(1).
    public static int trapRainWaterOptimized(int[] heights) {
        int length = heights.length;
        if (length == 0) {
            return 0;
        }

        // maxHeightToLeft[i] is the tallest bar from index 0 through i.
        int[] maxHeightToLeft = new int[length];
        maxHeightToLeft[0] = heights[0];

        for (int i = 1; i < length; i++) {
            maxHeightToLeft[i] = Math.max(maxHeightToLeft[i - 1], heights[i]);
        }

        // maxHeightToRight[i] is the tallest bar from index i through the end.
        int[] maxHeightToRight = new int[length];
        maxHeightToRight[length - 1] = heights[length - 1];

        for (int i = length - 2; i >= 0; i--) {
            maxHeightToRight[i] = Math.max(maxHeightToRight[i + 1], heights[i]);
        }

        int totalTrappedWater = 0;

        for (int currentIndex = 0; currentIndex < length; currentIndex++) {
            // Water above this bar is bounded by the shorter of the tallest bars on either side.
            int waterAtCurrentIndex = Math.min(
                    maxHeightToLeft[currentIndex],
                    maxHeightToRight[currentIndex]
            ) - heights[currentIndex];
            totalTrappedWater += waterAtCurrentIndex;
        }

        // Time: O(n); space: O(n) for the two maximum-height arrays.
        return totalTrappedWater;
    }
}

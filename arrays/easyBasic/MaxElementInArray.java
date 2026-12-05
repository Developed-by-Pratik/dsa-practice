package arrays.easyBasic;

public class MaxElementInArray {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 90, 20, 60};
        int max = Integer.MIN_VALUE;
        int maxCount = 0;

        // Track the maximum value and the number of times it appears.
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                maxCount = 1;
            } else if (arr[i] == max) {
                maxCount++;
            }
        }

        // Elements not equal to the maximum have at least one greater element.
        int count = arr.length - maxCount;

        System.out.println("Max : " + max);
        System.out.println("Count : " + count);
    }

}

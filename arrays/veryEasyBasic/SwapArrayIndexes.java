package arrays.veryEasyBasic;

import java.util.Arrays;

public class SwapArrayIndexes {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        Arrays.stream(arr).forEach(n -> System.out.print(n + " "));

        int idx1 = 0;
        int idx2 = 4;

        // Swap the values at the selected indexes.
        int temp = arr[idx1];
        arr[idx1] = arr[idx2];
        arr[idx2] = temp;

        System.out.println();
        Arrays.stream(arr).forEach(n -> System.out.print(n + " "));
    }
}

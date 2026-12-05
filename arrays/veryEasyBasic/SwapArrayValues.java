package arrays.veryEasyBasic;

import java.util.Arrays;

public class SwapArrayValues {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        Arrays.stream(arr).forEach(n -> System.out.print(n + " "));

        swap(arr);
        System.out.println();

        Arrays.stream(arr).forEach(n -> System.out.print(n + " "));
    }

    static int[] swap(int[] arr) {
        // Swap the values at indexes 1 and 3.
        int temp = arr[1];
        arr[1] = arr[3];
        arr[3] = temp;
        return arr;
    }

}

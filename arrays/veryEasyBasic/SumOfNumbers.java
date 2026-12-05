package arrays.veryEasyBasic;

public class SumOfNumbers {

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, -5, 20, -10, -25};
        int sum = 0;

        // Add every array element, including negative values.
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        System.out.println("Sum : " + sum);
    }
}

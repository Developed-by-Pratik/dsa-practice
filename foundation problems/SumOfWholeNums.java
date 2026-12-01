public class SumOfWholeNums {

    public static void main(String[] args) {
        // Sum of the first n whole numbers (0, 1, 2, ..., n - 1)
        // Formula: (n - 1) * n / 2  |  Time Complexity: O(1)
        int n = 10;
        int sum = (n - 1) * n / 2;

        System.out.println(sum);
    }
}

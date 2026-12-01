import java.util.Scanner;

public class SumOfNaturalNums {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 10;

        // Approach 1: Gauss's Formula - Time Complexity: O(1)
        int sum = n * (n + 1) / 2;
        System.out.println(sum);

        /*
        // Approach 2: Iterative Loop — Time Complexity: O(n)
        // Runtime estimates (assuming ~10^8 operations/sec):
        //   10^8  operations ≈ 1 sec
        //   10^9  operations ≈ 10 sec
        //   10^18 operations ≈ 317 years

        int loopSum = 0;
        for (int i = 1; i <= n; i++) {
            loopSum += i;
            System.out.println("loop = " + i);
        }
        System.out.println(loopSum);
        */

        sc.close();
    }
}

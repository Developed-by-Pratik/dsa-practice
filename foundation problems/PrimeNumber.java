import java.util.Scanner;

public class PrimeNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Optimal Approach - T: O(√n), S: O(1)

        // A prime number has exactly two factors: 1 and itself.
        if (n <= 1) {
            System.out.println(n + " is Not Prime!");
            sc.close();
            return;
        }

        boolean isPrime = true;

        // Check only up to sqrt(n), using n / i to avoid overflow.
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        sc.close();

        // Print the result.
        if (isPrime) {
            System.out.println(n + " is Prime!");
        } else {
            System.out.println(n + " is Not Prime!");
        }
    }

}

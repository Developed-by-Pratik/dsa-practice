import java.util.Scanner;

public class FactorsOfNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Linear approach: print every factor of n.
        // Time complexity: O(n)
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + "\t");
            }
        }
        System.out.println();

        // Optimized approach: count paired factors up to sqrt(n).
        // Time complexity: O(sqrt(n))
        int count = 0;
        for (int i = 1; i * i <= n; i++) {
            if (i * i == n) {
                count++;
            } else if (n % i == 0) {
                count += 2;
            }
        }
        System.out.print(count + "\t");
        sc.close();
    }
}

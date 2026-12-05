public class SquareRoot {

    public static void main(String[] args) {
        int n = 69;
        int ans = 1;
        int i = 1;

        // Keep the largest integer whose square is at most n.
        while (i * i <= n) {
            ans = i;
            i++;
        }
        System.out.println(ans);
    }
}

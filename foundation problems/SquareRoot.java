public class SquareRoot {
    public static void main(String[] args) {
        int n = 69;
        int ans = 1;
        int i = 1;

        while(i*i <= n) {
            ans = i;
            i++;
        }
        System.out.println(ans);
    }
}

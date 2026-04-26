public class Dynamicpro {

    static int[] memo;

    static void initMemo(int n) {
        memo = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            memo[i] = -1;
        }
    }

    static int fibMemo(int n) {
        if (n <= 1) {
            return n;
        }
        if (memo[n] != -1) {
            return memo[n];
        }
        memo[n] = fibMemo(n - 1) + fibMemo(n - 2);
        return memo[n];
    }

    public static void main(String[] args) {
        int n = 10;
        initMemo(n);

        for (int i = 0; i < n; i++) {
            System.out.print(fibMemo(i) + " ");
        }
    }
}
 
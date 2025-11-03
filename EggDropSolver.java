public class EggDropSolver {

    public static int findOptimalFirstDrop(int m, int n) {

        int[][] dp = new int[m + 1][n + 1];
        int[][] first_drop = new int[m + 1][n + 1];

        for (int k = 1; k <= m; k++) {
            dp[k][1] = 1;
            first_drop[k][1] = 1;
            dp[k][0] = 0;
        }

        for (int f = 1; f <= n; f++) {
            dp[1][f] = f;
            first_drop[1][f] = 1;
        }

        for (int k = 2; k <= m; k++) {
            for (int f = 2; f <= n; f++) {
                dp[k][f] = Integer.MAX_VALUE;
                for (int x = 1; x <= f; x++) {
                    int breaks = dp[k - 1][x - 1];
                    int survives = dp[k][f - x];
                    int res = 1 + Math.max(breaks, survives);
                    if (res < dp[k][f]) {
                        dp[k][f] = res;
                        first_drop[k][f] = x;
                    }
                }
            }
        }

        return first_drop[m][n];
    }

}
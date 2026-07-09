public class DPSolver {
    public int solve(Item[] items, int maxW, int maxV) {
        int n = items.length;
        int[][][] dp = new int[n + 1][maxW + 1][maxV + 1];

        for (int i = 1; i <= n; i++) {
            Item item = items[i - 1];
            for (int w = 0; w <= maxW; w++) {
                for (int v = 0; v <= maxV; v++) {
                    if (item.weight <= w && item.volume <= v) {
                        dp[i][w][v] = Math.max(
                                dp[i - 1][w][v],
                                item.profit + dp[i - 1][w - item.weight][v - item.volume]
                        );
                    } else {
                        dp[i][w][v] = dp[i - 1][w][v];
                    }
                }
            }
        }
        return dp[n][maxW][maxV];
    }
}
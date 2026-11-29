
class Solution {

    public int helper(int[] prices, int index, int buy, int fee, int n, int[][] dp) {

        if (index == n) {
            return 0;
        }

        if (dp[index][buy] != -1) {
            return dp[index][buy];
        }

        if (buy == 1) {

            int take = -prices[index] + helper(prices, index + 1, 0, fee, n, dp);

            int notTake = helper(prices, index + 1, 1, fee, n, dp);

            return dp[index][buy] = Math.max(take, notTake);

        } else {

            int sell = prices[index] - fee + helper(prices, index + 1, 1, fee, n, dp);

            int notSell = helper(prices, index + 1, 0, fee, n, dp);

            return dp[index][buy] = Math.max(sell, notSell);
        }
    }

    public int maxProfit(int[] prices, int fee) {

        int n = prices.length;

        int[][] dp = new int[n][2];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2; j++) {
                dp[i][j] = -1;
            }
        }

        return helper(prices, 0, 1, fee, n, dp);
    }
}

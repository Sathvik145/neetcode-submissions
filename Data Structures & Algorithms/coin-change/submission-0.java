class Solution {
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;

        int[][] dp = new int[n][amount + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        int ans = solve(coins, n - 1, amount, dp);

        return ans >= 1e9 ? -1 : ans;
    }

    int solve(int[] coins, int i, int amount, int[][] dp) {
        if (amount == 0) return 0;

        if (i == 0) {
            if (amount % coins[0] == 0) {
                return amount / coins[0];
            }
            return (int)1e9;
        }

        if (dp[i][amount] != -1) {
            return dp[i][amount];
        }

        int notTake = solve(coins, i - 1, amount, dp);

        int take = (int)1e9;

        if (coins[i] <= amount) {
            take = 1 + solve(coins, i, amount - coins[i], dp);
        }

        return dp[i][amount] = Math.min(take, notTake);
    }
}
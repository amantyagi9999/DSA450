package com.dsa.dp;
import java.util.Arrays;

public class CoinChange {

	public static void main(String[] args) {
		int[] coin = { 2, 5, 3, 6 };
		System.out.print(count(coin, coin.length, 10));
	}

	public static long count(int coins[], int N, int sum) {
		int[][] dp = new int[N][sum+1];
		for (int[] row : dp) {
			Arrays.fill(row, -1);
		}
		return solve(coins, N, sum, dp, 0);
	}

	public static int solve(int[] coin, int n, int sum, int[][] dp, int i) {
		if (i == n)
			return 0;

		if (sum == 0)
			return 1;

		if (dp[i][sum] != -1)
			return dp[i][sum];

		int exclude = solve(coin, n, sum, dp, i + 1);
		int include = 0;

		if (sum >= coin[i]) {
			include = solve(coin, n, sum - coin[i], dp, i);
		}

		dp[i][sum] = include + exclude;

		return dp[i][sum];
	}

}

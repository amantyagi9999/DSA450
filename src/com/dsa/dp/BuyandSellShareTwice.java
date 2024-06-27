package com.dsa.dp;

import java.util.Arrays;

public class BuyandSellShareTwice {

	public static void main(String[] args) {
		int prices[] = { 10, 22, 5, 75, 65, 80 };
		System.out.print(maxProfit(prices.length, prices));
	}

	public static int maxProfit(int n, int[] price) {
		int k = 2;
		int[][] dp = new int[n][k * 2];
		for (int[] r : dp)
			Arrays.fill(r, -1);

		return solve(0, 0, k, n, price, dp);
	}

	public static int solve(int i, int txn, int k, int n, int[] price, int[][] dp) {
		if (i == n || 2 * k == txn)
			return 0;

		int profit = 0;
		if (dp[i][txn] != -1)
			return dp[i][txn];

		if (txn % 2 == 0) {
			profit = Math.max(solve(i + 1, txn, k, n, price, dp), solve(i, txn + 1, k, n, price, dp) - price[i]);
		} else {
			profit = Math.max(solve(i + 1, txn, k, n, price, dp), solve(i, txn + 1, k, n, price, dp) + price[i]);

		}

		dp[i][txn] = profit;

		return dp[i][txn];

	}

}

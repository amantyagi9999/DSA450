package com.dsa.dp;

import java.util.Arrays;

public class MinimumCostBuyRice {

	public static void main(String[] args) {
		int[] arr = { 100, 5, -1, 100, 100 };
		System.out.print(minCost(5, 4, arr));
	}

	public static int minCost(int n, int w, int[] cost) {
		int[][] dp = new int[n][w + 1];
		for (int[] r : dp)
			Arrays.fill(r, -1);
		int mincost = solve(n - 1, n, w, cost, dp);
		return mincost == Integer.MAX_VALUE ? -1 : mincost;
	}

	public static int solve(int i, int n, int w, int[] cost, int[][] dp) {
		if (w == 0)
			return 0;
		if (i <0 )
			return Integer.MAX_VALUE;

		if (dp[i][w] != -1)
			return dp[i][w];

		int exc = solve(i - 1, n, w, cost, dp);

		int inc = Integer.MAX_VALUE;
		if (w >= i + 1 && cost[i] != -1) {
			inc = cost[i] + solve(i, n, w - i - 1, cost, dp);
		}

		return dp[i][w] = Math.min(exc, inc);

	}

}

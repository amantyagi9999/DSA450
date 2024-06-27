package com.dsa.dp;

import java.util.*;

public class Knapsack01 {

	public static void main(String[] args) {
		int values[] = { 1, 2, 3 };
		int weight[] = { 4, 5, 1 };
		System.out.print(knapSack(4, weight, values, weight.length));
	}

	static int knapSack(int W, int wt[], int val[], int n) {
		int[][] dp = new int[n][W + 1];
		for (int[] row : dp)
			Arrays.fill(row, -1);
		return solve(0, W, wt, val, dp, n);
	}

	public static int solve(int i, int w, int[] weight, int[] value, int[][] dp, int n) {
		if (i == n) {
			if (weight[0] <= w)
				return value[0];
			else
				return 0;
		}

		if (dp[i][w] != -1)
			return dp[i][w];

		int nottake = solve(i + 1, w, weight, value, dp, n);
		int take = Integer.MIN_VALUE;
		if (weight[i] <= w)
			take = value[i] + solve(i + 1, w - weight[i], weight, value, dp, n);

		return dp[i][w] = Math.max(nottake, take);

	}

}

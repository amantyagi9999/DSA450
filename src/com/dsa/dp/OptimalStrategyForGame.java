package com.dsa.dp;

import java.util.Arrays;

public class OptimalStrategyForGame {

	public static void main(String[] args) {
		int arr[] = { 5, 3, 7, 10 };

		System.out.print(maximumAmount(arr, arr.length));

	}

	static long maximumAmount(int arr[], int n) {
		int[][] dp = new int[n + 1][n + 1];
		for (int[] r : dp)
			Arrays.fill(r, -1);

		return solve(arr, 0, n - 1, dp);
	}

	public static int solve(int[] arr, int i, int n, int[][] dp) {
		if (i > n)
			return 0;

		if (i == n)
			dp[i][n] = arr[i];

		if (dp[i][n] != -1)
			return dp[i][n];

		int l = arr[i] + Math.min(solve(arr, i + 2, n, dp), solve(arr, i + 1, n - 1, dp));
		int r = arr[n] + Math.min(solve(arr, i, n - 2, dp), solve(arr, i + 1, n - 1, dp));

		return dp[i][n] = Math.max(l, r);

	}

}

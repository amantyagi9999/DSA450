package com.dsa.dp;

import java.util.Arrays;

public class LongestIncreasingSubsequence {

	public static void main(String[] args) {
		int n = 6;
		int a[] = { 5, 8, 3, 7, 9, 1 };
		System.out.print(longestSubsequence(n, a));
	}

	static int longestSubsequence(int n, int a[]) {
		int[][] dp = new int[n][n + 1];
		for (int[] r : dp)
			Arrays.fill(r, -1);

		return solve(0, n, -1, a, dp);
	}

	public static int solve(int i, int n, int prev, int[] a, int[][] dp) {
		if (i == n)
			return 0;

		if (dp[i][prev + 1] != -1)
			return dp[i][prev + 1];

		int exclude = solve(i + 1, n, prev, a, dp);

		int include = 0;

		if (prev == -1 || a[i] > a[prev]) {
			include = 1 + solve(i + 1, n, i, a, dp);
		}

		dp[i][prev + 1] = Math.max(exclude, include);
		return dp[i][prev + 1];
	}

}

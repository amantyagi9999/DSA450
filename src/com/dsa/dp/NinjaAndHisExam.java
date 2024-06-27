package com.dsa.dp;

import java.util.Arrays;

public class NinjaAndHisExam {

	public static void main(String[] args) {
		System.out.print(countWays(17));
	}

	public static int countWays(int n) {
		int[] arr = { 2, 5, 7 };
		int[][] dp = new int[arr.length][n+1];
		for (int[] r : dp)
			Arrays.fill(r, -1);
		return solve(0, arr.length, arr, n, dp);
	}

	public static int solve(int i, int n, int[] arr, int k, int[][] dp) {
		if (k == 0)
			return 1;
		if (k < 0 || i >= n)
			return 0;
		
		if(dp[i][k] != -1)
			return dp[i][k];

		int exc = solve(i + 1, n, arr, k, dp);
		int inc = 0;

		if (k >= arr[i])
			inc = solve(i, n, arr, k - arr[i], dp);

		return dp[i][k] = exc + inc;
	}

}

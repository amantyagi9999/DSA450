package com.dsa.dp;

import java.util.Arrays;

public class MatrixChainMultiplication {

	public static void main(String[] args) {
		int[] arr = { 10, 20,30,40 };
		System.out.print(matrixMultiplication(arr, arr.length));
	}

	public static int matrixMultiplication(int[] arr, int N) {
		int[][] dp = new int[N][N];
		for (int[] r : dp)
			Arrays.fill(r, -1);
		return solve(arr, 1, N - 1, dp);
	}

	public static int solve(int[] arr, int i, int j, int[][] dp) {
		if (i == j)
			return 0;
		
		if(dp[i][j] != -1)
				return dp[i][j];

		int min = Integer.MAX_VALUE;

		for (int k = i; k < j; k++) {
			int ans = solve(arr, i, k, dp) + solve(arr, k + 1, j, dp) + arr[i - 1] * arr[k] * arr[j];

			min = Math.min(ans, min);
		}

		return dp[i][j] = min;
	}

}

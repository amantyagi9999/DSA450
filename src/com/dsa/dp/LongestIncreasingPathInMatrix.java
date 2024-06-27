package com.dsa.dp;

import java.util.Arrays;

public class LongestIncreasingPathInMatrix {

	public static void main(String[] args) {
		int[][] matrix = { { 9, 9, 4 }, { 6, 6, 8 }, { 2, 1, 1 } };
		System.out.print(longestIncreasingPath(matrix));
	}

	public static int longestIncreasingPath(int[][] matrix) {
		int m = matrix.length;
		int n = matrix[0].length;
		int[][] dp = new int[m][n];
		for (int[] r : dp)
			Arrays.fill(r, -1);
		int ans = 1;
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				int len = solve(i, j, m, n, matrix, dp);
				ans = Math.max(ans, len);
			}
		}

		return ans;
	}

	public static int solve(int r, int c, int m, int n, int[][] arr, int[][] dp) {
		if (r < 0 || r >= m || c < 0 || c >= n)
			return 0;
		
		if(dp[r][c] != -1)
				return dp[r][c];

		int max = 1;

		if (c < n - 1 && arr[r][c] < arr[r][c + 1]) {
			max = Math.max(max, 1 + solve(r, c + 1, m, n, arr, dp));
		}

		if (c > 0 && arr[r][c] < arr[r][c - 1]) {
			max = Math.max(max, 1 + solve(r, c - 1, m, n, arr, dp));
		}

		if (r < m - 1 && arr[r][c] < arr[r + 1][c]) {
			max = Math.max(max, 1 + solve(r + 1, c, m, n, arr, dp));
		}

		if (r > 0 && arr[r][c] < arr[r - 1][c]) {
			max = Math.max(max, 1 + solve(r - 1, c, m, n, arr, dp));
		}

		return dp[r][c] = max;
	}

}

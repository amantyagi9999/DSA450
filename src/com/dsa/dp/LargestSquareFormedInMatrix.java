package com.dsa.dp;

import java.util.Arrays;

public class LargestSquareFormedInMatrix {

	public static void main(String[] args) {
		// int[][] mat = { { 1, 1, 1, 1 }, { 0, 1, 1, 0 }, { 0, 0, 0, 0 } };
		int[][] mat = { { 1, 1 }, { 1, 1 } };
		System.out.print(maxSquare(2, 2, mat));
	}

	static int maxi = 0;

	static int maxSquare(int n, int m, int mat[][]) {
		int[][] dp = new int[n + 1][m + 1];
		int maxi = 0;

		for (int i = n - 1; i >= 0; i--) {
			for (int j = m - 1; j >= 0; j--) {
				int right = dp[i][j + 1];
				int dig = dp[i + 1][j + 1];
				int down = dp[i + 1][j];

				if (mat[i][j] == 1) {
					dp[i][j] = 1 + Math.min(right, Math.min(dig, down));
					maxi = Math.max(dp[i][j], maxi);
				}
			}
		}
		return maxi * maxi;

	}

}

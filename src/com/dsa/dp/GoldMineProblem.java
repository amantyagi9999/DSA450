package com.dsa.dp;

import java.util.Arrays;

public class GoldMineProblem {

	public static void main(String[] args) {
		int[][] mine = { { 10, 33, 13, 15 }, { 22, 21, 4, 1, }, { 5, 0, 2, 3 }, { 0, 6, 14, 2 } };
		System.out.print(maxGoldCollected(mine, 4, 4));
	}

	public static int maxGoldCollected(int[][] mine, int n, int m) {
		int[][] dp = new int[n][m];
		for (int[] r : dp) {
			Arrays.fill(r, -1);
		}

		int maxgold = 0;
		for (int i = 0; i < n; i++) {
			int gold = solve(i, 0, n, m, mine, dp);
			maxgold = Math.max(maxgold, gold);
		}

		return maxgold;

	}

	public static int solve(int r, int c, int n, int m, int[][] arr, int[][] dp) {
		if (r < 0 || r >= n || c < 0 || c >= m)
			return 0;

		if (dp[r][c] != -1)
			return dp[r][c];

		int right = arr[r][c] + solve(r, c + 1, n, m, arr, dp);
		int rightdown = arr[r][c] + solve(r + 1, c + 1, n, m, arr, dp);
		int rightup = arr[r][c] + solve(r - 1, c + 1, n, m, arr, dp);

		return dp[r][c] = Math.max(right, Math.max(rightdown, rightup));
	}

}

package com.dsa.dp;

import java.util.Arrays;

public class LCSof3Strings {

	public static void main(String[] args) {
		System.out.print(LCS("rohit", "virat", "rahul"));
	}

	public static int LCS(String a, String b, String c) {
		int n = a.length();
		int m = b.length();
		int p = c.length();

		int[][][] dp = new int[n][m][p];
		for (int[][] row : dp) {
			for (int[] r : row) {
				Arrays.fill(r, -1);
			}
		}

		return solve(n - 1, a, m - 1, b, p - 1, c, dp);

	}

	public static int solve(int i, String s, int j, String t, int k, String c, int[][][] dp) {
		if (i < 0 || j < 0 || k < 0)
			return 0;

		if (dp[i][j][k] != -1)
			return dp[i][j][k];

		if (s.charAt(i) == t.charAt(j) && t.charAt(j) == c.charAt(k))
			return dp[i][j][k] = 1 + solve(i - 1, s, j - 1, t, k - 1, c, dp);

		else
			return dp[i][j][k] = Math.max(solve(i - 1, s, j, t, k, c, dp),
					Math.max(solve(i, s, j - 1, t, k, c, dp), solve(i, s, j, t, k - 1, c, dp)));

	}

}

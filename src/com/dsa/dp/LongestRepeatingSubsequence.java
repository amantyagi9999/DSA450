package com.dsa.dp;

import java.util.Arrays;

public class LongestRepeatingSubsequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public int LongestRepeatingSubsequence(String str) {
		int n = str.length();
		int m = n;
		int[][] dp = new int[n][m];
		for (int[] row : dp)
			Arrays.fill(row, -1);
		return solve(0, str, 0, str, dp);
	}

	public int solve(int i, String s, int j, String t, int[][] dp) {
		if (i > s.length() - 1 || j > t.length() - 1)
			return 0;
		if (dp[i][j] != -1)
			return dp[i][j];

		if (s.charAt(i) == t.charAt(j) && i != j)
			dp[i][j] = 1 + solve(i + 1, s, j + 1, t, dp);
		else
			dp[i][j] = Math.max(solve(i + 1, s, j, t, dp), solve(i, s, j + 1, t, dp));

		return dp[i][j];

	}

}

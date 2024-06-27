package com.dsa.dp;

import java.util.Arrays;

public class LongestCommonSubsequence {

	public static void main(String[] args) {
		System.out.print(lcs(6, 6, "ABCDGH", "AEDFHR"));
	}

	static int lcs(int n, int m, String str1, String str2) {
		int[][] dp = new int[n][m];
		for (int[] row : dp)
			Arrays.fill(row, -1);
		return solve(n - 1, str1, m - 1, str2, dp);
	}

	public static int solve(int i, String s, int j, String t, int[][] dp) {
		if (i < 0 || j < 0)
			return 0;

		if (dp[i][j] != -1)
			return dp[i][j];

		if (s.charAt(i) == t.charAt(j))
			return dp[i][j] = 1 + solve(i - 1, s, j - 1, t, dp);

		else
			return dp[i][j] = Math.max(solve(i - 1, s, j, t, dp), solve(i, s, j - 1, t, dp));

	}

}

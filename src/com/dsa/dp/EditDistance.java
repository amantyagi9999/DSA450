package com.dsa.dp;

import java.util.*;

public class EditDistance {

	public static void main(String[] args) {
		System.out.print(editDistance("abc", "dc"));
	}

	public static int editDistance(String str1, String str2) {
		int n = str1.length();
		int m = str2.length();
		int[][] dp = new int[n + 1][m + 1];

		for (int[] r : dp) {
			Arrays.fill(r, -1);
		}
		return solve(n, str1, m, str2, dp);
	}

	public static int solve(int i, String s, int j, String t, int[][] dp) {

		if (i == 0)
			return j;
		if (j == 0)
			return i;

		if (dp[i][j] != -1)
			return dp[i][j];

		if (s.charAt(i - 1) == t.charAt(j - 1)) {
			dp[i][j] = solve(i - 1, s, j - 1, t, dp);
		} else {
			dp[i][j] = 1 + Math.min(Math.min(solve(i - 1, s, j, t, dp), solve(i, s, j - 1, t, dp)),
					solve(i - 1, s, j - 1, t, dp));
		}

		return dp[i][j];
	}
}

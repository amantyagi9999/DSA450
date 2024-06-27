package com.dsa;

import java.util.*;

public class CountPalindromicSubsequences {
	static long mod = (long) (10e9 + 7);

	public static void main(String[] args) {
		System.out.print(countPS("abcd"));
	}

	public static long countPS(String str) {
		int n = str.length();
		long[][] dp = new long[n][n];
		for (long[] row : dp)
			Arrays.fill(row, -1);
		return solve(str, 0, str.length() - 1, dp);
	}

	public static long solve(String str, int i, int j, long[][] dp) {
		if (i == j)
			return 1;
		if (i > j)
			return 0;
		if (dp[i][j] != -1)
			return dp[i][j];

		if (str.charAt(i) == str.charAt(j)) {
			dp[i][j] = ((solve(str, i + 1, j, dp) % mod + solve(str, i, j - 1, dp) % mod) % mod + 1) % mod;
		} else {
			dp[i][j] = (solve(str, i + 1, j, dp) % mod + solve(str, i, j - 1, dp) % mod
					- solve(str, i + 1, j - 1, dp) % mod + mod) % mod;
		}

		return dp[i][j];
	}

}

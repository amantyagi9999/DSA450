package com.dsa;

public class ShuffleTwoStrings {

	public static void main(String[] args) {
		System.out.print(isInterleave("ab", "bc", "bbac"));

	}

	public static boolean solve(int i, String a, int j, String b, int k, String c, boolean[][] dp) {

		if (i == 0 && j == 0 && k == 0)
			return true;

		if (dp[i][j])
			return dp[i][j];

		if (k > 0 && i > 0 && j > 0 && c.charAt(k - 1) == a.charAt(i - 1) && c.charAt(k - 1) == b.charAt(j - 1)) {
			dp[i][j] = solve(i - 1, a, j, b, k - 1, c, dp) || solve(i, a, j - 1, b, k - 1, c, dp);
		} else if (k > 0 && i > 0 && c.charAt(k - 1) == a.charAt(i - 1)) {
			dp[i][j] = solve(i - 1, a, j, b, k - 1, c, dp);
		} else if (k > 0 && j > 0 && c.charAt(k - 1) == b.charAt(j - 1)) {
			dp[i][j] = solve(i, a, j - 1, b, k - 1, c, dp);
		} else
			dp[i][j] = false;

		return dp[i][j];

	}

	public static boolean isInterleave(String a, String b, String c) {
		if (a.length() + b.length() != c.length())
			return false;

		boolean[][] dp = new boolean[a.length() + 1][b.length() + 1];
		return solve(a.length(), a, b.length(), b, c.length(), c, dp);
	}

}

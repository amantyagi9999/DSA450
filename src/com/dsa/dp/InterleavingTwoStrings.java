package com.dsa.dp;

import java.util.Arrays;

public class InterleavingTwoStrings {

	public static void main(String[] args) {
		String a = "aab";
		String b = "abc";
		String c = "aaabbc";
		System.out.print(isInterleave(a, b, c));
	}

	public static boolean isInterleave(String a, String b, String c) {
		if (c.length() != a.length() + b.length())
			return false;

		boolean[][][] dp = new boolean[a.length() + 1][b.length() + 1][c.length() + 1];

		return isPossible(a, b, c, 0, 0, 0, dp);
	}

	public static boolean isPossible(String a, String b, String c, int i, int j, int k, boolean[][][] dp) {
		if (k == c.length())
			return i == a.length() && j == b.length();

		if (i == a.length())
			return c.substring(k).equals(b.substring(j));

		if (j == b.length())
			return c.substring(k).equals(a.substring(i));

		if (dp[i][j][k] != false)
			return dp[i][j][k];

		boolean check = false;

		if (a.charAt(i) == b.charAt(j) && a.charAt(i) == c.charAt(k)) {
			check = isPossible(a, b, c, i + 1, j + 1, k, dp) || isPossible(a, b, c, i + 1, j, k + 1, dp);
		} else {
			if (a.charAt(i) == c.charAt(k))
				check = isPossible(a, b, c, i + 1, j, k + 1, dp);
			else if (b.charAt(j) == c.charAt(k))
				check = isPossible(a, b, c, i, j + 1, k + 1, dp);

		}

		dp[i][j][k] = check;
		return check;

	}

}

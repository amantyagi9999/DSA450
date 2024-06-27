package com.dsa.dp;

import java.util.*;

public class LongestCommonSubstring {

	public static void main(String[] args) {
		String S1 = "ABCDGH";
		String S2 = "ACDGHR";
		System.out.print(longestCommonSubstr(S1, S2, S1.length(), S2.length()));
		;

	}

	static int longestCommonSubstr(String s1, String s2, int n, int m) {
		int[][] dp = new int[n + 1][m + 1];
		int ans = 0;

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= m; j++) {

				if (s1.charAt(i - 1) == s2.charAt(j - 1)) {

					dp[i][j] = 1 + dp[i - 1][j - 1];
					ans = Math.max(ans, dp[i][j]);
				} else
					dp[i][j] = 0;
			}
		}

		return ans;
	}

}

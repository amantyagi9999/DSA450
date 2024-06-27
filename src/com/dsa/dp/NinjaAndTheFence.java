package com.dsa.dp;

import java.util.Arrays;

public class NinjaAndTheFence {

	public static void main(String[] args) {
		System.out.print(numberOfWays(3, 3));

	}

	static int M = 1000000007;

	public static int numberOfWays(int n, int k) {
		int[] dp = new int[n + 1];
		Arrays.fill(dp, -1);
		return solve(n, k, dp);
	}

	public static int solve(int n, int k, int[] dp) {
		if (n == 1)
			return k;

		if (n == 2)
			return k + k * (k - 1);

		if (dp[n] != -1)
			return dp[n];

		int same = (int) (1l * solve(n - 2, k, dp) * (k - 1));
		int diff = (int) (1l * solve(n - 1, k, dp) * (k - 1));

		dp[n] = (same+ diff) % M;
		return dp[n];

	}

}

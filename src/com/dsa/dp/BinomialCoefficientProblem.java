package com.dsa.dp;

public class BinomialCoefficientProblem {

	public static void main(String[] args) {
		int n = 69;
		int r = 43;
		System.out.print(nCr(n, r));
	}

	static int mod = 100000009;

	static int nCr(int n, int r) {
		if (r > n) {
			return 0;
		}

		int dp[] = new int[r + 1];

		if ((n - r) < r) {
			r = n - r;
		}

		double mod = Math.pow(10, 9) + 7;
		dp[0] = 1;

		for (int i = 1; i <= n; i++) {
			for (int j = Math.min(r, i); j > 0; j--) {
				dp[j] = (int) ((dp[j - 1] + dp[j]) % mod);
			}
		}
		return dp[r];
	}

	public static int solve(int n, int r, int[][] dp) {
		if (r == 0 || n == r)
			return 1;

		if (dp[n][r] != -1)
			return dp[n][r];

		return dp[n][r] = (solve(n - 1, r - 1, dp) + solve(n - 1, r, dp)) % mod;
	}

}

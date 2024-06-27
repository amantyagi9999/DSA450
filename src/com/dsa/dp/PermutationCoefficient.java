package com.dsa.dp;

public class PermutationCoefficient {

	public static void main(String[] args) {
		System.out.print(P(5, 3));
	}

	public static int P(int n, int k) {
		int mod = 1000000007;
		int[] dp = new int[n + 1];
		dp[0] = 1;

		for (int i = 1; i <= n; i++) {
			dp[i] = dp[i - 1] * i;
		}

		return (dp[n] / dp[n - k]) % mod;

	}

	public static int factorial(int num) {
		double mod = Math.pow(10, 9) + 7;
		int f = 1;
		for (int i = 1; i <= num; i++) {
			f = (int) ((f * i) % mod);
		}
		return f;
	}

}

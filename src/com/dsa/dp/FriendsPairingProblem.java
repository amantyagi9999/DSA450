package com.dsa.dp;

public class FriendsPairingProblem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public long countFriendsPairings(int n) {
		int mod = 1000000007;
		long[] dp = new long[n + 1];
		dp[0] = dp[1] = 1;

		for (int i = 2; i <= n; i++) {
			dp[i] = (dp[i - 1] % mod + (dp[i - 2] * (i - 1)) % mod) % mod;
		}

		return dp[n];

	}

}

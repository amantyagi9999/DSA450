package com.dsa.dp;

public class CoinGameWinnerWhereEveryPlayerHasThreeChoices {

	public static void main(String[] args) {
		System.out.print(coinGameWinner(5, 3, 4));
	}

	public static int coinGameWinner(int n, int a, int b) {
		boolean[] dp = new boolean[n + 1];
		return solve(n, a, b, dp) ? 1 : 0;
	}

	public static boolean solve(int n, int a, int b, boolean[] dp) {

		if (n == 1 || a == 0 || b == 0)
			return true;

		if (dp[n] != false)
			return dp[n];

		boolean c1 = n >= 1 ? solve(n - 1, a, b, dp) : true;
		boolean ca = n >= a ? solve(n - a, a, b, dp) : true;
		boolean cb = n >= b ? solve(n - b, a, b, dp) : true;

		return dp[n] = !c1 || !ca || !cb;
	}

}

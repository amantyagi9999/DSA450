package com.dsa.dp;

import java.util.Arrays;

public class EggDroppingPuzzle {

	public static void main(String[] args) {
		System.out.print(eggDrop(2, 10));
	}

	static int eggDrop(int n, int k) {
		int[][] dp = new int[n + 1][k + 1];
		for (int[] r : dp)
			Arrays.fill(r, -1);
		return solve(n, k, dp);
	}

	public static int solve(int e, int f, int[][] dp) {
		if (f == 0 || f == 1)
			return f;

		if (e == 1)
			return f;

		if (dp[e][f] != -1)
			return dp[e][f];

		int ans = Integer.MAX_VALUE;

		for (int k = 1; k <= f; k++) {
			int bbreak = solve(e - 1, k - 1, dp);
			int notbreak = solve(e, f - k, dp);
			int floor = 1 + Math.max(bbreak, notbreak);

			ans = Math.min(ans, floor);

		}

		return dp[e][f] = ans;

	}

	public static int solve2(int e, int f, int[][] dp) {
		if (f == 0 || f == 1)
			return f;

		if (e == 1)
			return f;

		if (dp[e][f] != -1)
			return dp[e][f];

		int ans = Integer.MAX_VALUE;
		int start = 1;
		int end = f;

		while (start <= end) {
			int mid = (start + end) / 2;
			int bbreak = solve(e - 1, mid - 1, dp);
			int notbreak = solve(e, f - mid, dp);
			int floor = 1 + Math.max(bbreak, notbreak);
			ans = Math.min(ans, floor);

			if (bbreak < notbreak)
				start = mid + 1;
			else
				end = mid - 1;
		}
		return dp[e][f] = ans;
	}

}

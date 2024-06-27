package com.dsa.dp;

import java.util.Arrays;

public class CutIntoSegments {

	public static void main(String[] args) {
		System.out.print(cutSegments(8, 3, 3, 3));
	}

	public static int cutSegments(int n, int x, int y, int z) {
		int[] dp = new int[n + 1];
		Arrays.fill(dp, -1);
		int max = solve(0, n, x, y, z, dp);
		return max < 0 ? 0 : max;
	}

	public static int solve(int i, int n, int x, int y, int z, int[] dp) {

		if (n == 0)
			return 0;
		if (n < 0)
			return Integer.MIN_VALUE;
		
		if(dp[n] != -1)
			return dp[n];

		int lenx = solve(i, n - x, x, y, z, dp) + 1;
		int leny = solve(i, n - y, x, y, z, dp) + 1;
		int lenz = solve(i, n - z, x, y, z, dp) + 1;

		return dp[n] = Math.max(lenx, Math.max(leny, lenz));

	}

}

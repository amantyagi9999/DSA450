package com.dsa.dp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MaximumSumIncreasingSubsequence {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(9, 1, 2, 8));
		System.out.print(maxIncreasingDumbbellsSum(arr, arr.size()));
	}

	public static int maxIncreasingDumbbellsSum(ArrayList<Integer> rack, int n) {
		int[][] dp = new int[n][n + 1];
		for (int[] r : dp)
			Arrays.fill(r, -1);

		return solve(0, n, -1, rack, dp);
	}

	public static int solve(int i, int n, int prev, ArrayList<Integer> rack, int[][] dp) {
		if (i == n)
			return 0;

		if (dp[i][prev + 1] != -1)
			return dp[i][prev + 1];

		int excludesum = solve(i + 1, n, prev, rack, dp);
		int includesum = 0;

		if (prev == -1 || rack.get(i) > rack.get(prev))
			includesum = rack.get(i) + solve(i + 1, n, i, rack, dp);

		dp[i][prev + 1] = Math.max(excludesum, includesum);
		return dp[i][prev + 1];

	}

}

package com.dsa.dp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MinimumSumSubarray {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>(List.of(1, 2, 5, 3));
		System.out.print(minimumSum(list, list.size()));
	}

	public static int minimumSum(ArrayList<Integer> arr, int n) {
		int[] dp = new int[n];
		Arrays.fill(dp, -1);
		return solve(0, n, arr, dp);
	}

	public static int solve(int i, int n, ArrayList<Integer> arr, int[] dp) {
		if (i == n)
			return Integer.MAX_VALUE;

		if (dp[i] != -1)
			return dp[i];

		int exc = solve(i + 1, n, arr, dp);
		int inc = arr.get(i) + solve(i + 1, n, arr, dp);
		return dp[i] = Math.min(exc, inc);

	}

}

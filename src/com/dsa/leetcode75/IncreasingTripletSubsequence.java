package com.dsa.leetcode75;

import java.util.Arrays;

public class IncreasingTripletSubsequence {

	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 4, 5 };
		System.out.print(increasingTriplet(nums));
	}

	public static boolean increasingTriplet(int[] nums) {
		int n = nums.length;
		int[][] dp = new int[n][n + 1];
		for (int[] r : dp)
			Arrays.fill(r, -1);
		return solve(0, n, -1, nums, dp) >= 3 ? true : false;

	}

	public static int solve(int i, int n, int prev, int[] arr, int[][] dp) {
		if (i == n)
			return 0;

		if (dp[i][prev+1] != -1)
			return dp[i][prev+1];

		int exc = solve(i + 1, n, prev, arr, dp);
		int inc = 0;
		if (prev == -1 || arr[i] > arr[prev]) {
			inc = 1 + solve(i + 1, n, i, arr, dp);
		}

		return dp[i][prev+1] = Math.max(exc, inc);
	}

}

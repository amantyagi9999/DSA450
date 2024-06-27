package com.dsa.dp;

public class LongestAlternatingSubsequence {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 5, 3, 10, 15, 12 };
		System.out.print(lSubsequence(arr, arr.length));
	}

	public static int lSubsequence2(int[] arr, int n) {
		int inc = 1;
		int dec = 1;

		for (int i = 1; i < n; i++) {
			if (arr[i] > arr[i - 1])
				inc = dec + 1;

			else if (arr[i] < arr[i - 1])
				dec = inc + 1;

		}

		return Math.max(dec, inc);
	}

	public static int helper(int[] arr, int startIndex, int n, int indicator, int[][] dp) {
		// Base case.
		if (startIndex >= arr.length) {
			return 0;
		}

		if (dp[startIndex][indicator] == 0) {
			int result = 0;
			for (int i = startIndex; i <= n; i++) {
				// All cases.
				if (indicator == 1 && arr[i - 1] < arr[i]) {
					result = Integer.max(result, 1 + helper(arr, i + 1, n, 0, dp));
				}

				else if (indicator == 0 && arr[i - 1] > arr[i]) {
					result = Integer.max(result, 1 + helper(arr, i + 1, n, 1, dp));
				}

				else {
					result = Integer.max(result, helper(arr, i + 1, n, indicator, dp));
				}
			}

			// Update the matrix.
			dp[startIndex][indicator] = result;
		}

		// Return for the current call.
		return dp[startIndex][indicator];
	}

	public static int lSubsequence(int[] arr, int n) {
		int[][] dp = new int[n][2];
		return 1 + Math.max(helper(arr, 1, n - 1, 1, dp), helper(arr, 1, n - 1, 0, dp));
	}

}

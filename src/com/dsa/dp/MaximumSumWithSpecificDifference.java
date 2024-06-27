package com.dsa.dp;

public class MaximumSumWithSpecificDifference {

	public static void main(String[] args) {
		int arr[] = { 3, 5, 10, 15, 17, 12, 9 };
		int k = 4;
		System.out.print(maxSumPairWithDifferenceLessThanK(arr, arr.length, k));
	}

	public static int maxSumPairWithDifferenceLessThanK(int[] arr, int n, int k) {
		return solve(arr, 0, n, -1, k);
	}

	public static int solve(int[] arr, int i, int n, int prev, int k) {
		if (i >= n)
			return 0;

		int exc = solve(arr, i + 2, n, prev, k);

		int inc = 0;

		if (prev == -1 || Math.abs(arr[prev] - arr[i]) < k) {
			inc = arr[prev] + arr[i] + solve(arr, i + 2, n, i, k);

		}

		return Math.max(exc, inc);

	}

}

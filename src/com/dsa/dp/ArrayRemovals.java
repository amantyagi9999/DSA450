package com.dsa.dp;

import java.util.*;

public class ArrayRemovals {

	public static void main(String[] args) {
		int[] arr = { 1, 3, 4, 9, 10, 11, 12, 17, 20 };
		// System.out.print(removals(arr, 9, 4));
		System.out.print(removals(arr, 9, 4));
	}

	public static int minRemovals(ArrayList<Integer> arr, int n, int k) {
		Collections.sort(arr);
		int i = 0, j = 0, m = 0;
		while (j < n) {
			if (arr.get(j) - arr.get(i) <= k) {
				j++;
			} else if (arr.get(j) - arr.get(i) > k) {
				i++;
			}
			m = Math.max(m, j - i);
		}
		return n - m;
	}

	static int removals(int[] arr, int n, int k) {
		Arrays.sort(arr);
		int[][] dp = new int[n][n];
		for (int[] r : dp)
			Arrays.fill(r, -1);
		return solve(0, n - 1, 0, k, arr, dp);
	}

	public static int solve(int i, int j, int count, int k, int[] arr, int[][] dp) {
		if (arr[j] - arr[i] <= k)
			return count;

		if (dp[i][j] != -1)
			return dp[i][j];

		int start = solve(i + 1, j, count + 1, k, arr, dp);
		int end = solve(i, j - 1, count + 1, k, arr, dp);

		return dp[i][j] = Math.min(start, end);
	}

}

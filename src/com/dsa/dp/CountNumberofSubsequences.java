package com.dsa.dp;

public class CountNumberofSubsequences {

	public static void main(String[] args) {
		int[] arr = { 2, 3, 5 };
		System.out.print(countSubsequences(arr, arr.length, 8));
	}

	public static int countSubsequences(int[] a, int n, int p) {
		return solve(0, n, p, a, 1) - 1;
	}

	public static int solve(int i, int n, int p, int[] a, int mul) {
		if (mul > p)
			return 0;
		if (i == n)
			return 1;

		int exclude = solve(i + 1, n, p, a, mul);
		int include = solve(i + 1, n, p, a, mul * a[i]);

		return include + exclude;

	}

}

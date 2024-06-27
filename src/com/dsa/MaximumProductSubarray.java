package com.dsa;

public class MaximumProductSubarray {

	public static void main(String[] args) {
		int[] arr = { 6, 0, 2, -4 };

		System.out.print(maxProduct(arr, arr.length));

	}

	static long maxProduct(int[] arr, int n) {
		int maxpro = arr[0];
		int minpro = arr[0];
		int ans = arr[0];
		ans = Math.max(maxpro, minpro);

		for (int i = 1; i < n; i++) {
			if (arr[i] < 0) {
				int temp = maxpro;
				maxpro = minpro;
				minpro = temp;
			}

			maxpro = Math.max(arr[i], arr[i] * maxpro);
			minpro = Math.min(arr[i], arr[i] * minpro);

			ans = Math.max(ans, Math.max(maxpro, minpro));

		}
		return ans;

	}

}

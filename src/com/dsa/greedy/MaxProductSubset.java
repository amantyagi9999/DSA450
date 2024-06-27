package com.dsa.greedy;

import java.util.Arrays;

public class MaxProductSubset {

	public static void main(String[] args) {
		int[] arr = { -2, -3, 0, 4, 3 };
		System.out.print(maxProductSubset(arr, arr.length));

	}

	public static long maxProductSubset(int[] arr, int n) {
		if (n == 1)
			return arr[0];

		int maxNeg = Integer.MIN_VALUE;
		int neg = 0;
		int zero = 0;
		int prod = 1;

		for (int i = 0; i < n; i++) {
			if (arr[i] == 0) {
				zero++;
				continue;
			}
			if (arr[i] < 0) {
				neg++;
				maxNeg = Math.max(maxNeg, arr[i]);
			}

			prod = prod * arr[i];

		}

		if (zero == n)
			return 0;

		if (neg % 2 == 1) {
			if (neg == 1 && zero > 0 && zero + neg == n) {
				return 0;
			}
			prod = prod / maxNeg;
		}
		return prod;
	}

}

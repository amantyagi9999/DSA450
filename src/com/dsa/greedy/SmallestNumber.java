package com.dsa.greedy;

public class SmallestNumber {

	public static void main(String[] args) {
		System.out.print(smallestNumber(2, 15));
	}

	public static String smallestNumber(Integer n, Integer k) {
		if (k == 0) {
			if (n == 1)
				return "0";
			else
				return "-1";
		}

		if (k > 9 * n)
			return "-1";



		int[] res = new int[n];
		k = k - 1;

		for (int i = n - 1; i >= 0; i--) {
			if (k > 9) {
				res[i] = 9;
				k = k - 9;
			} else {
				res[i] = k;
				k = 0;
			}

		}

		res[0] = res[0] + 1;
		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < n; i++) {
			sb.append(res[i]);
		}

		return sb.toString();

	}

}

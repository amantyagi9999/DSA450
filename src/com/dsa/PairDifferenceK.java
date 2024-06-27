package com.dsa;

public class PairDifferenceK {

	public static void main(String[] args) {
		int[] arr = { 4, 7, 9 };
		System.out.print(isPairDifferenceK(arr, arr.length, 2));
	}

	public static String isPairDifferenceK(int[] arr, int n, int k) {
		int start = 0;
		int high = 1;

		while (high < n) {
			int diff = arr[high] - arr[start];
			if (diff == k)
				return "Yes";
			if (diff < k)
				high++;

			else
				start++;

		}

		return "No";
	}

}

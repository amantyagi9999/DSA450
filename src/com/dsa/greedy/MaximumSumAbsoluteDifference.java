package com.dsa.greedy;

import java.util.*;

public class MaximumSumAbsoluteDifference {

	public static void main(String[] args) {
		int[] arr = { 8, 2, 7, 6, 1 };
		System.out.print(maxAbsSum(arr, arr.length));
	}

	public static int maxAbsSum(int[] arr, int n) {
		Arrays.sort(arr);
		List<Integer> list = new ArrayList<>();
		for (int i = 0; i < n / 2; i++) {
			list.add(arr[i]);
			list.add(arr[n - i - 1]);
		}

		if (n % 2 == 1)
			list.add(arr[n / 2]);

		int ans = Math.abs(list.get(0) - list.get(n - 1));

		for (int i = 0; i < n - 1; i++) {
			ans = ans + Math.abs(list.get(i) - list.get(i + 1));
		}

		return ans;

	}

}

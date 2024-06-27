package com.dsa.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MaxSumAfterKNegations {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>(List.of(5, -2, 5, -4, 5, -12, 5, 5, 5, 20));
		// System.out.print(maxSumAfterKflips(list, 4, list.size()));

		int[] arr = { 5, -2, 5, -4, 5, -12, 5, 5, 5, 20 };
		System.out.print(maxSumAfterKflips(arr, 4, arr.length));
	}

	public static long maxSumAfterKflips(int[] a, int k, int n) {
		Arrays.sort(a);
		int j = 0;
		for (int i = 0; i < n; i++) {
			if (a[i] < 0 && k > 0) {
				a[i] = -a[i];
				k--;
				j++;
			}
		}

		Arrays.sort(a);
		while (k > 0) {
			a[0] = -a[0];
			k--;
		}
		long sum = 0;
		for (long i : a) {
			sum += i;
		}

		return sum;
	}

}

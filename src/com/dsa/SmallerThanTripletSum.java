package com.dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SmallerThanTripletSum {

	public static void main(String[] args) {
		int[] arr = { 1, 5, 2, 3, 4, 6, 7 };
		System.out.print(threeSumSmaller(arr.length, arr, 9));
	}

	public static int threeSumSmaller(int n, int[] arr, int target) {
		Arrays.sort(arr);
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		int c = 0;

		for (int i = 0; i < n ; i++) {
			int j = i + 1;
			int k = n - 1;

			while (j < k) {
				int sum = arr[i] + arr[j] + arr[k];
				if (sum < target) {
					ArrayList<Integer> list = new ArrayList<>(List.of(arr[i], arr[j], arr[k]));
					ans.add(list);
					c = c + k - j;
					j++;
				} else
					k--;

			}
		}
		System.out.print(ans);
		return c;
	}

}

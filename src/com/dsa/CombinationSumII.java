package com.dsa;

import java.util.*;

public class CombinationSumII {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 3, 5 };
		System.out.print(CombinationSum2(arr, arr.length, 7));

	}

	public static List<List<Integer>> CombinationSum2(int arr[], int n, int k) {
		List<List<Integer>> ans = new ArrayList<>();
		ArrayList<Integer> list = new ArrayList<Integer>();
		solve(0, n, k, arr, list, ans);
		return ans;
	}

	public static void solve(int i, int n, int k, int[] arr, ArrayList<Integer> list, List<List<Integer>> ans) {
		if (k == 0) {
			ans.add(new ArrayList<>(list));
			return;
		}

		for (int j = i; j < n; j++) {
			if (j > i && arr[j] == arr[j - 1])
				continue;
			if (arr[j] > k)
				break;

			list.add(arr[j]);
			solve(j + 1, n, k - arr[j], arr, list, ans);
			list.remove(list.size() - 1);
		}
	}

}

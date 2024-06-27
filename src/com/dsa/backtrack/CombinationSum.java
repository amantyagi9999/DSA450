package com.dsa.backtrack;

import java.util.*;

public class CombinationSum {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(7, 2, 6, 5));
		System.out.print(combinationSum(arr, 16));

	}

	static ArrayList<ArrayList<Integer>> combinationSum(ArrayList<Integer> A, int B) {
		Collections.sort(A);
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		ArrayList<Integer> list = new ArrayList<>();
		explore(0, A, list, ans, B);
		return ans;
	}

	public static void explore(int i, ArrayList<Integer> arr, ArrayList<Integer> list,
			ArrayList<ArrayList<Integer>> ans, int target) {
		if (i == arr.size()) {
			if (target == 0)

				ans.add(new ArrayList<>(list));
			return;
		}

		if (arr.get(i) <= target) {
			list.add(arr.get(i));
			explore(i, arr, list, ans, target - arr.get(i));
			list.remove(list.size() - 1);
		}
		explore(i + 1, arr, list, ans, target);

	}

}

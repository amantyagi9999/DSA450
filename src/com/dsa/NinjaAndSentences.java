package com.dsa;

import java.util.ArrayList;

public class NinjaAndSentences {

	public static void main(String[] args) {
		ArrayList<ArrayList<String>> arr = new ArrayList<>();
		ArrayList<String> list = new ArrayList<>();
		list.add("you");
		list.add("we");
		arr.add(list);
		ArrayList<String> list2 = new ArrayList<>();
		list2.add("sleep");
		list2.add("drink");
		arr.add(list2);

		ArrayList<ArrayList<String>> ans = new ArrayList<>();
		createSentences(arr, ans);
		System.out.print(ans);
	}

	public static void createSentences(ArrayList<ArrayList<String>> arr, ArrayList<ArrayList<String>> ans) {
		int n = arr.size();
		int m = arr.get(0).size();
		ArrayList<String> list = new ArrayList<>();
		solve(0, n, m, arr, ans, list);
	}

	public static void solve(int i, int r, int c, ArrayList<ArrayList<String>> arr, ArrayList<ArrayList<String>> ans,
			ArrayList<String> list) {
		if (i == r) {
			ArrayList<String> temp = new ArrayList<>(list);
			ans.add(temp);
		} else {
			for (int j = 0; j < c; j++) {
				list.add(arr.get(i).get(j));
				solve(i + 1, r, c, arr, ans, list);
				list.remove(list.size() - 1);

			}
		}

	}

}

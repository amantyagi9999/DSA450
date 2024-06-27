package com.dsa;

import java.util.*;

public class BishuAndSoldiers {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(2, 3, 3, 4, 6, 7));
		ArrayList<Integer> query = new ArrayList<>(List.of(3, 6, 7));
		System.out.print(searchInTheArray(arr, query, arr.size(), query.size()));

	}

	public static ArrayList<Integer> searchInTheArray(ArrayList<Integer> arr, ArrayList<Integer> queries, int n,
			int q) {
		ArrayList<Integer> ans = new ArrayList<Integer>();
		Collections.sort(arr);

		for (int i = 0; i < q; i++) {
			int sum = 0;
			int qu = queries.get(i);
			for (int j = 0; j < n; j++) {
				if (arr.get(j) <= qu) {
					sum = sum + arr.get(j);
				} else
					break;
			}
			ans.add(sum);

		}
		return ans;

	}

}

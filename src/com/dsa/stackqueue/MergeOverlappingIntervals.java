package com.dsa.stackqueue;

import java.util.*;

public class MergeOverlappingIntervals {

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
		ArrayList<Integer> list1 = new ArrayList<>(List.of(1, 4));
		arr.add(list1);
		ArrayList<Integer> list2 = new ArrayList<>(List.of(3, 5));
		arr.add(list2);
		ArrayList<Integer> list3 = new ArrayList<>(List.of(6, 8));
		arr.add(list3);
		ArrayList<Integer> list4 = new ArrayList<>(List.of(10, 12));
		arr.add(list4);
		ArrayList<Integer> list5 = new ArrayList<>(List.of(8, 9));
		arr.add(list5);

		System.out.print(mergeIntervals(arr));
	}

	public static ArrayList<ArrayList<Integer>> mergeIntervals(ArrayList<ArrayList<Integer>> arr) {
		Collections.sort(arr, new Comparator<ArrayList<Integer>>() {
			public int compare(ArrayList<Integer> a, ArrayList<Integer> b) {
				return a.get(0) - b.get(0);
			}
		});
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		ArrayList<Integer> curr = arr.get(0);
		ans.add(curr);

		for (int i = 1; i < arr.size(); i++) {
			if (curr.get(1) >= arr.get(i).get(0))
				curr.set(1, Math.max(curr.get(1), arr.get(i).get(1)));
			else {
				curr = arr.get(i);
				ans.add(curr);
			}

		}

		return ans;

	}

}

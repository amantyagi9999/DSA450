package com.dsa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class KthSmallestIntegerInRanges {

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> ranges = new ArrayList<>();
		ranges.add(new ArrayList<>(List.of(6, 8)));
		ranges.add(new ArrayList<>(List.of(50, 97)));
		ranges.add(new ArrayList<>(List.of(5, 30)));
		ranges.add(new ArrayList<>(List.of(7, 66)));
		ranges.add(new ArrayList<>(List.of(15, 76)));
		ranges.add(new ArrayList<>(List.of(23, 34)));
		ranges.add(new ArrayList<>(List.of(42, 83)));
		ranges.add(new ArrayList<>(List.of(7, 66)));

		ArrayList<Integer> query = new ArrayList<>(List.of(1, 48, 93, 40, 17, 94, 17, 3));

		System.out.print(kthSmallest(ranges, query));

	}

	public static ArrayList<Integer> kthSmallest(ArrayList<ArrayList<Integer>> ranges, ArrayList<Integer> queries) {

		Collections.sort(ranges, new Comparator<ArrayList<Integer>>() {
			@Override
			public int compare(ArrayList<Integer> l1, ArrayList<Integer> l2) {
				if (l1.get(0).equals(l2.get(0))) {
					return l1.get(0) - l2.get(0);
				}
				return l1.get(0) - l2.get(0);

			}
		});

		ArrayList<ArrayList<Integer>> mergeRanges = new ArrayList<ArrayList<Integer>>();
		int curStart = 0, curEnd = Integer.MIN_VALUE;

		for (int i = 0; i < ranges.size(); i++) {
			if (ranges.get(i).get(0) > curEnd) {
				if (curEnd != Integer.MIN_VALUE) {
					ArrayList<Integer> temp = new ArrayList<Integer>();
					temp.add(curStart);
					temp.add(curEnd);
					mergeRanges.add(temp);
				}
				curStart = ranges.get(i).get(0);
			}
			curEnd = Math.max(curEnd, ranges.get(i).get(1));
		}

		ArrayList<Integer> temp = new ArrayList<Integer>();
		temp.add(curStart);
		temp.add(curEnd);
		mergeRanges.add(temp);

		ArrayList<Integer> result = new ArrayList<Integer>();
		for (int i = 0; i < queries.size(); i++) {
			result.add(-1);
		}

		for (int i = 0; i < queries.size(); i++) {
			// Finding answer of ith query.
			int count = 0;
			for (int j = 0; j < mergeRanges.size(); j++) {
				count += mergeRanges.get(j).get(1) - mergeRanges.get(j).get(0) + 1;
				if (count >= queries.get(i)) {
					// Assign (count - queries[i])th number from the end.
					result.set(i, (mergeRanges.get(j).get(1) - (count - queries.get(i))));
					break;
				}
			}
		}

		return result;

	}

}

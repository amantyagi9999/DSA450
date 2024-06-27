package com.dsa;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Mediansubarraysofaparticularsize {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(1, 2, 3, 4, 4, 3, 2, 1));

		System.out.print(findMedian(arr, arr.size(), 4));

	}

	public static ArrayList<Double> findMedian(ArrayList<Integer> arr, int n, int m) {

		ArrayList<Double> ans = new ArrayList<>();
		double mediansum = 0d;

		for (int i = 0; i < n; i++) {

			int nextsize = i + m;
			if (nextsize <= n) {
				mediansum = 0;
				List<Integer> list = arr.subList(i, nextsize);
				Collections.sort(list);
				if (m % 2 != 0) {
					mediansum = (double) list.get(m / 2);
				}
				if (m % 2 == 0) {
					mediansum = (double) (list.get(m / 2) + list.get(m / 2 - 1)) / 2;
				}

				ans.add(mediansum);

			}

		}

		return ans;

	}

}

package com.dsa.greedy;

import java.util.PriorityQueue;

public class SmallestRangeFromKSortedList {

	public static void main(String[] args) {
		int[][] arr = { { 1, 1 }, { 9, 12 }, { 4, 9 } };
		System.out.print(kSorted(arr, 3, 2));
	}

	public static int kSorted(int[][] a, int k, int n) {

		int s = a[0][0];
		int e = 0;

		for (int i = 0; i < k; i++) {
			PriorityQueue<Integer> pq = new PriorityQueue<>();
			for (int j = 0; j < n; j++) {
				pq.add(a[i][j]);
			}

			while (!pq.isEmpty()) {
				if (e < pq.peek()) {
					e = pq.poll();
					break;
				} else {
					pq.poll();
				}

			}

		}

		return e - s + 1;

	}

}

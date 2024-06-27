package com.dsa.greedy;

import java.util.*;

public class ConnectNRopesWithMinimumCost {

	public static void main(String[] args) {
		int[] arr = { 4, 3, 2, 6 };
		System.out.print(connectRopes(arr));
	}

	public static long connectRopes(int[] arr) {
		int n = arr.length;
		Arrays.sort(arr);
		PriorityQueue<Integer> pq = new PriorityQueue<>();

		for (int i = 0; i < n; i++) {
			pq.add(arr[i]);
		}
		long ans = 0;

		while (pq.size() > 1) {
			int a = pq.remove();
			int b = pq.remove();
			ans = ans + a + b;
			pq.add(a + b);
		}
		return ans;

	}
}

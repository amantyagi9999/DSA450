package com.dsa.heap;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class KthLargestSumSubarray {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(4, 1));
		System.out.print(getKthLargest(arr, 2));
	}

	public static int getKthLargest(ArrayList<Integer> arr, int k) {
		PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
		int n = arr.size();
		for (int i = 0; i < n; i++) {
			int sum = 0;
			for (int j = i; j < n; j++) {
				sum = sum + arr.get(j);
				pq.add(sum);
			}
		}

		while (!pq.isEmpty() && k > 1) {
			pq.poll();
			k--;
		}
		return pq.peek();
	}

}

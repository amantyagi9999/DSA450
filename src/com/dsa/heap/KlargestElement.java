package com.dsa.heap;

import java.util.*;

public class KlargestElement {

	public static void main(String[] args) {
		int[] arr = { 3, 4, 2, 1 };
		Klargest(arr, 2, arr.length);
	}

	public static int[] Klargest(int[] a, int k, int n) {
		PriorityQueue<Integer> pq = new PriorityQueue<>((a1, b1) -> b1 - a1);
		int[] ans = new int[k];
		for (int i = 0; i < n; i++) {
			pq.add(a[i]);
		}

		int index = k - 1;
		while (!pq.isEmpty() && k != 0) {
			if (k != 0) {
				ans[index] = pq.remove();
				index--;
				k--;
			}
		}

		return ans;
	}

}

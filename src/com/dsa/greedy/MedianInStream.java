package com.dsa.greedy;

import java.util.*;

public class MedianInStream {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3 };
		System.out.print(findMedian(arr, arr.length));
	}

	public static int[] findMedian(int[] arr, int n) {
		PriorityQueue<Integer> left = new PriorityQueue<>(Collections.reverseOrder());
		PriorityQueue<Integer> right = new PriorityQueue<>();
		int[] ans = new int[n];
		for (int i = 0; i < n; i++) {
			add(arr[i], left, right);
			ans[i] = getMid(left, right);

		}
		return ans;
	}

	public static void add(int num, PriorityQueue<Integer> left, PriorityQueue<Integer> right) {
		if (left.size() == right.size()) {
			right.add(num);
			left.add(right.remove());
		} else {
			left.add(num);
			right.add(left.remove());
		}

	}

	public static int getMid(PriorityQueue<Integer> left, PriorityQueue<Integer> right) {
		if (left.size() == right.size()) {
			return (left.peek() + right.peek()) / 2;
		} else {
			return left.peek();
		}

	}
}

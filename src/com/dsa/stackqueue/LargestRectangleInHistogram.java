package com.dsa.stackqueue;

import java.util.*;

public class LargestRectangleInHistogram {

	public static void main(String[] args) {
		long arr[] = { 6, 8 };
		System.out.print(getMaxArea(arr, arr.length));
	}

	public static long getMaxArea(long hist[], long n) {
		long[] left = leftSmaller(hist);
		long[] right = rightSmaller(hist);
		long area = 0l;
		for (int i = 0; i < left.length; i++) {
			area = Math.max(area, (right[i] - left[i] + 1) * hist[i]);

		}

		return area;

	}

	public static long[] leftSmaller(long arr[]) {
		int n = arr.length;
		Stack<Long> s = new Stack<Long>();
		long[] left = new long[arr.length];

		for (int i = 0; i < n; i++) {

			while (!s.isEmpty() && arr[i] <= arr[s.peek().intValue()])
				s.pop();

			if (s.isEmpty())
				left[i] = 0;
			else
				left[i] = s.peek() + 1;

			s.add((long) i);

		}
		return left;

	}

	public static long[] rightSmaller(long arr[]) {
		int n = arr.length;
		Stack<Long> s = new Stack<Long>();
		long[] right = new long[arr.length];

		for (int i = n - 1; i >= 0; i--) {

			while (!s.isEmpty() && arr[i] <= arr[s.peek().intValue()])
				s.pop();

			if (s.isEmpty())
				right[i] = n - 1;
			else
				right[i] = s.peek() - 1;

			s.add((long) i);

		}
		return right;

	}

}

package com.dsa;

import java.util.Stack;

public class MaximumSizeRectangleAll1 {

	public static void main(String[] args) {
		int[][] mat = { { 0, 1, 1, 0 }, { 1, 1, 1, 1 }, { 1, 1, 1, 1 }, { 1, 1, 0, 0 } };
		System.out.print(maxArea(mat, 4, 4));
	}

	public static int maxArea(int arr[][], int n, int m) {
		int[] height = new int[n];
		int ans = 0;

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (arr[i][j] == 1)
					height[j]++;
				else
					height[j] = 0;
			}
			int area = areaInHistogram(height);
			ans = Math.max(ans, area);
		}

		return ans;

	}

	public static int areaInHistogram(int[] arr) {
		int n = arr.length;
		Stack<Integer> st = new Stack<>();
		int currarea = 0;
		for (int i = 0; i <= n; i++) {
			while (!st.isEmpty() && (i == n || arr[st.peek()] >= arr[i])) {
				int h = arr[st.pop()];
				int w = i;
				if (!st.isEmpty())
					w = i - st.peek() - 1;

				currarea = Math.max(currarea, w * h);
			}
			st.push(i);
		}

		return currarea;
	}

}

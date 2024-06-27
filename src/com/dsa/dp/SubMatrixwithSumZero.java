package com.dsa.dp;

import java.util.*;

public class SubMatrixwithSumZero {

	public static void main(String[] args) {
		int[][] mat = { { 1, 2, 3 }, { 2, -3, -2 }, { 3, 4, 5 } };
		System.out.print(largestSubmatrixWithSumZero(mat, 3, 3));
	}

	public static int largestSubmatrixWithSumZero(int[][] mat, int n, int m) {
		int[] temp = new int[n];

		int fup = 0;
		int fdown = 0;
		int fleft = 0;
		int fright = 0;
		int maxlen = Integer.MIN_VALUE;

		for (int left = 0; left < m; left++) {
			Arrays.fill(temp, 0);
			for (int right = left; right < m; right++) {

				for (int i = 0; i < n; i++) {
					temp[i] = temp[i] + mat[i][right];
				}

				int[] up = new int[1];
				int[] down = new int[1];

				boolean s = sumZero(temp, up, down, n);

				int ele = (down[0] - up[0] + 1) * (right - left + 1);

				if (s && ele > maxlen) {
					maxlen = ele;
					fup = up[0];
					fdown = down[0];
					fleft = left;
					fright = right;
				}
			}

		}
		return maxlen;
	}

	public static boolean sumZero(int[] temp, int[] s, int[] e, int n) {
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		int sum = 0;
		int max = 0;
		for (int i = 0; i < n; i++) {
			sum = sum + temp[i];
			if (temp[i] == 0 && max == 0) {
				s[0] = i;
				e[0] = i;
				max = 1;
			}

			if (sum == 0) {
				if (max < i + 1) {
					s[0] = 0;
					e[0] = 0;
				}
				max = i + 1;
			}

			if (map.containsKey(sum)) {
				int old = max;
				max = Math.max(max, i - map.get(sum));
				if (old < max) {
					e[0] = i;
					s[0] = map.get(sum) + 1;
				}
			} else {
				map.put(sum, i);
			}

		}

		return max != 0;

	}

}

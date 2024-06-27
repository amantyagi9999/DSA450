package com.dsa.dp;

import java.util.*;

public class LargestSubMatrixWithEqual0sAnd1s {

	public static void main(String[] args) {
		int[][] mat = { { 0, 1, 0, 1, 1 }, { 0, 1, 0, 1, 0 }, { 0, 1, 0, 1, 1 }, { 0, 1, 0, 1, 1 } };
		System.out.print(largestSubMatrix(4, 5, mat));
	}

	public static int largestSubMatrix(int n, int m, int[][] arr) {
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (arr[i][j] == 0)
					arr[i][j] = -1;
			}
		}
		return largestSubmatrixWithSumZero(arr, n, m);
	}

	public static int largestSubmatrixWithSumZero(int[][] mat, int n, int m) {
		int ans = 0;
		int[] temp = new int[m];

		for (int i = 0; i < n; i++) {
			Arrays.fill(temp, 0);
			for (int j = i; j < n; j++) {
				for (int k = 0; k < m; k++) {
					temp[k] = temp[k] + mat[j][k];
				}

				int len = tempLen(temp);
				ans = Math.max(ans, (j - i + 1) * len);
			}
		}
		return ans;
	}

	public static int tempLen(int[] arr) {
		int sum = 0, ans = 0;
		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
			if (sum == 0)
				ans = i + 1;

			if (map.containsKey(sum)) {
				ans = Math.max(ans, i - map.get(sum));
			} else
				map.put(sum, i);
		}
		return ans;
	}

}

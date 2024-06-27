package com.dsa.dp;

import java.util.*;

public class MaximumSumRectangle {

	public static void main(String[] args) {
		int[][] arr = { { -1, -2 }, { -3, -4 } };
		System.out.print(maxSumRectangle(arr));

	}

	public static int maxSumRectangle(int[][] arr) {
		int ans = Integer.MIN_VALUE;
		int n = arr.length;
		int m = arr[0].length;
		int[] temp = new int[m];

		for (int i = 0; i < n; i++) {
			Arrays.fill(temp, 0);
			for (int j = i; j < n; j++) {
				for (int k = 0; k < m; k++) {
					temp[k] = temp[k] + arr[j][k];
				}

				int len = tempLen(temp);
				ans = Math.max(ans, len);
			}
		}
		return ans;
	}

	public static int tempLen(int[] arr) {
		int sum = 0;
		int ans = Integer.MIN_VALUE;
		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
			if (sum > ans)
				ans = Math.max(ans, sum);

			if (sum < 0)
				sum = 0;
		}
		return ans;
	}

}

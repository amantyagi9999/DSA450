package com.dsa.dp;

import java.util.*;

public class MaximumLengthPairChain {

	public static void main(String[] args) {
		int[][] arr = { { 5, 8 }, { 3, 4 }, { 3, 4 } };
		System.out.print(maxLengthChain(arr, arr.length));
	}

	public static int maxLengthChain(int[][] p, int n) {
		Arrays.sort(p, (a, b) -> a[1] - b[1]);
		int ans = 1;
		int end = p[0][1];

		for (int i = 1; i < n; i++) {
			if (end < p[i][0]) {
				ans++;
				end = p[i][1];
			}
		}
		return ans;

	}

}

package com.dsa;

public class FindASpecificPairInMatrix {

	public static void main(String[] args) {
		int[][] arr = { { -1, -2, -3 }, { -4, -5, -6 }, { -7, -8, -9 } };

		System.out.print(findMaxValue(arr, arr.length));

	}

	public static int findMaxValue(int mat[][], int n) {
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		int ans = Integer.MIN_VALUE;

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if (i == j) {
					min = Math.min(min, mat[i][j]);
					max = Math.max(max, mat[i][j]);
				}

				ans = Math.max(ans, max - min);
			}
		}

		return ans;
	}

}

package com.dsa.dp;

import java.util.*;

public class MinCostPath {

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> arr = new ArrayList<>();

		arr.add(new ArrayList<Integer>(List.of(2, 3, 1)));
		arr.add(new ArrayList<Integer>(List.of(1, 2, 1)));
		arr.add(new ArrayList<Integer>(List.of(2, 2, 3)));

		System.out.print(getMinPathSum(arr));

	}

	public static int getMinPathSum(ArrayList<ArrayList<Integer>> matrix) {
		int n = matrix.size();
		int m = matrix.get(0).size();
		int[][] dp = new int[n + 1][m + 1];
		for (int[] r : dp)
			Arrays.fill(r, -1);
		return solve(0, 0, n, m, matrix, dp);
	}

	public static int solve(int r, int c, int n, int m, ArrayList<ArrayList<Integer>> matrix, int[][] dp) {

		if (r >= n || c >= m)
			return Integer.MAX_VALUE;

		if (r == n - 1 && c == m - 1)
			return matrix.get(r).get(c);

		if (dp[r][c] != -1)
			return dp[r][c];

		int down = solve(r + 1, c, n, m, matrix, dp);
		int right = solve(r, c + 1, n, m, matrix, dp);
		int downright = solve(r + 1, c + 1, n, m, matrix, dp);

		return dp[r][c] = matrix.get(r).get(c) + Math.min(down, Math.min(right, downright));

	}

}

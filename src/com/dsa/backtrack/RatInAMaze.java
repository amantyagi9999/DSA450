package com.dsa.backtrack;

import java.util.ArrayList;

public class RatInAMaze {

	public static void main(String[] args) {
		int[][] mat = { { 1, 0, 0, 0 }, { 1, 1, 0, 0 }, { 1, 1, 0, 0 }, { 0, 1, 1, 1 } };
		System.out.print(findSum(mat, mat.length));
	}

	public static ArrayList<String> findSum(int[][] arr, int n) {
		ArrayList<String> ans = new ArrayList<>();
		solve(0, 0, n, arr, "", ans);
		return ans;
	}

	public static void solve(int r, int c, int n, int[][] mat, String way, ArrayList<String> ans) {

		if (mat[n - 1][n - 1] == 0)
			return;

		if (r == n - 1 && c == n - 1) {
			ans.add(way);
			return;
		}

		if (mat[r][c] == 0)
			return;

		mat[r][c] = 0;

		if (r < n - 1) {
			solve(r + 1, c, n, mat, way + "D", ans);
		}

		if (c > 0) {

			solve(r, c - 1, n, mat, way + "L", ans);

		}

		if (c < n - 1) {

			solve(r, c + 1, n, mat, way + "R", ans);

		}
		if (r > 0) {

			solve(r - 1, c, n, mat, way + "U", ans);

		}

		mat[r][c] = 1;

	}

}

package com.dsa.backtrack;

import java.util.ArrayList;

public class LongestRoute {

	public static void main(String[] args) {
		int[][] arr = { { 1, 1, 0 }, { 0, 1, 1 }, { 1, 1, 1 }, { 0, 1, 1 } };
		System.out.print(longestPath(4, 3, arr, 1, 1, 2, 0));

	}

	public static int longestPath(int n, int m, int[][] mat, int sx, int sy, int dx, int dy) {
		ArrayList<String> ans = new ArrayList<>();

		explore(sx, sy, dx, dy, mat, n, m, "", ans);
		System.out.print("Ans.." + ans);
		int path = Integer.MIN_VALUE;
		for (int i = 0; i < ans.size(); i++) {
			path = Math.max(path, ans.get(i).length());
		}
		return path;

	}

	public static void explore(int sx, int sy, int dx, int dy, int[][] mat, int n, int m, String way,
			ArrayList<String> ans) {
		if (mat[dx][dy] == 0)
			return;

		if (sx == dx && sy == dy) {
			ans.add(way);
			return;
		}
		if (mat[sx][sy] == 0)
			return;

		mat[sx][sy] = 0;

		if (sx < n - 1) {
			explore(sx + 1, sy, dx, dy, mat, n, m, way + "D", ans);
		}

		if (sy > 0) {
			explore(sx, sy - 1, dx, dy, mat, n, m, way + "L", ans);
		}

		if (sy < m - 1) {
			explore(sx, sy + 1, dx, dy, mat, n, m, way + "R", ans);
		}
		if (sx > 0) {
			explore(sx - 1, sy, dx, dy, mat, n, m, way + "U", ans);
		}

		mat[sx][sy] = 1;

	}

}

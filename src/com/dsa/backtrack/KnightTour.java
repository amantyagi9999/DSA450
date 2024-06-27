package com.dsa.backtrack;

import java.util.*;

public class KnightTour {

	public static void main(String[] args) {
		System.out.print(knightTour(5, 5));
	}

	public static ArrayList<ArrayList<Integer>> knightTour(int n, int m) {
		ArrayList<ArrayList<Integer>> chess = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			ArrayList<Integer> list = new ArrayList<>();
			for (int j = 0; j < n; j++) {
				list.add(-1);
			}
			chess.add(list);
		}
		boolean[][] vis = new boolean[n][m];
		backtrack(0, 0, n, m, chess, vis, 0);
		return chess;
	}

	public static boolean backtrack(int r, int c, int n, int m, ArrayList<ArrayList<Integer>> ans, boolean[][] vis,
			int pos) {

		if (pos == m * n - 1) {
			return true;
		}

		ans.get(r).set(c, pos);
		vis[r][c] = true;

		if (r + 2 < n && c + 1 < m && !vis[r + 2][c + 1]) {
			if (backtrack(r + 2, c + 1, n, m, ans, vis, pos + 1))
				return true;
		}

		if (r - 2 >= 0 && c + 1 < m && !vis[r - 2][c + 1]) {
			if (backtrack(r - 2, c + 1, n, m, ans, vis, pos + 1))
				return true;
		}

		if (r - 2 >= 0 && c - 1 >= 0 && !vis[r - 2][c - 1]) {
			if (backtrack(r - 2, c - 1, n, m, ans, vis, pos + 1))
				return true;
		}

		if (r + 2 < n && c - 1 >= 0 && !vis[r + 2][c - 1]) {
			if (backtrack(r + 2, c - 1, n, m, ans, vis, pos + 1))
				return true;
		}

		if (c + 2 < m && r + 1 < n && !vis[r + 1][c + 2]) {
			if (backtrack(r + 1, c + 2, n, m, ans, vis, pos + 1))
				return true;
		}

		if (c + 2 < m && r - 1 >= 0 && !vis[r - 1][c + 2]) {
			if (backtrack(r - 1, c + 2, n, m, ans, vis, pos + 1))
				return true;
		}

		if (c - 2 >= 0 && r + 1 < n && !vis[r + 1][c - 2]) {
			if (backtrack(r + 1, c - 2, n, m, ans, vis, pos + 1))
				return true;
		}

		if (c - 2 >= 0 && r - 1 >= 0 && !vis[r - 1][c - 2]) {
			if (backtrack(r - 1, c - 2, n, m, ans, vis, pos + 1))
				return true;
		}

		ans.get(r).set(c, -1);
		vis[r][c] = false;

		return false;

	}

}

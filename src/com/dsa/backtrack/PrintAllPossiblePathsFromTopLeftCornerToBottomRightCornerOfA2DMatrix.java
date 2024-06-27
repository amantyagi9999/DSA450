package com.dsa.backtrack;

import java.util.ArrayList;

public class PrintAllPossiblePathsFromTopLeftCornerToBottomRightCornerOfA2DMatrix {

	public static void main(String[] args) {
		int[][] mat = { { 5, 10 }, { 15, 20 }, { 25, 30 } };
		System.out.print(printAllPaths(mat, 3, 2));
	}

	public static ArrayList<ArrayList<Integer>> printAllPaths(int[][] mat, int n, int m) {
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		explore(0, 0, n, m, mat, ans, new ArrayList<>());
		// return ans.toArray(new int[ans.size()][ans.get(0).size()]);
		return ans;
	}

	public static void explore(int r, int c, int n, int m, int[][] mat, ArrayList<ArrayList<Integer>> ans,
			ArrayList<Integer> list) {

		list.add(mat[r][c]);
		if (r == n - 1 && c == m - 1) {
			ans.add(new ArrayList<>(list));
			list.remove(list.size() - 1);
			return;
		}

		if (r + 1 < n) {
			explore(r + 1, c, n, m, mat, ans, list);
		}

		if (c + 1 < m) {
			explore(r, c + 1, n, m, mat, ans, list);
		}

		list.remove(list.size() - 1);
	}

}

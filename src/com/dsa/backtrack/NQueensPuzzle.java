package com.dsa.backtrack;

import java.util.ArrayList;

public class NQueensPuzzle {

	public static void main(String[] args) {
		System.out.print(nQueens(4));
	}

	public static ArrayList<ArrayList<Integer>> nQueens(int n) {
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		int[][] chess = new int[n][n];
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				chess[i][j] = 0;
			}
		}
		backtrack(0, chess, ans);
		return ans;
	}

	public static void backtrack(int col, int[][] chess, ArrayList<ArrayList<Integer>> ans) {
		if (col == chess.length) {
			ans.add(construct(chess));
			return;
		}

		for (int row = 0; row < chess.length; row++) {
			if (isValid(row, col, chess)) {
				chess[row][col] = 1;
				backtrack(col + 1, chess, ans);
				chess[row][col] = 0;
			}
		}

	}

	public static boolean isValid(int r, int c, int[][] arr) {
		int i = r;
		int j = c;

		while (r >= 0 && c >= 0) {
			if (arr[r][c] == 1)
				return false;
			r--;
			c--;
		}

		r = i;
		c = j;
		while (c >= 0) {
			if (arr[r][c] == 1)
				return false;
			c--;
		}

		r = i;
		c = j;
		while (c >= 0 && r < arr.length) {
			if (arr[r][c] == 1)
				return false;
			c--;
			r++;
		}
		return true;

	}

	public static ArrayList<Integer> construct(int[][] chess) {
		ArrayList<Integer> list = new ArrayList<>();
		for (int i = 0; i < chess.length; i++) {
			for (int j = 0; j < chess.length; j++) {
				list.add(chess[i][j]);

			}
		}

		return list;

	}

}

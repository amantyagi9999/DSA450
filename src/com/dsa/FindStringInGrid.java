package com.dsa;

import java.util.*;

public class FindStringInGrid {
	static int[] x = { -1, -1, -1, 0, 0, 1, 1, 1 };
	static int[] y = { -1, 0, 1, -1, 1, -1, 0, 1 };

	public static void main(String[] args) {
		String[] grid = { "RIAN", "IAIR", "AIRI" };
		System.out.print(wordSearch(grid, 3, 4, "AIR"));
	}

	public static int wordSearch(String grid[], int n, int m, String word) {
		char[][] arr = new char[n][];
		for (int i = 0; i < n; i++) {
			char[] charr = grid[i].toCharArray();
			arr[i] = charr;
		}
		return searchWord(arr, word);
	}

	public static int searchWord(char[][] grid, String word) {
		int n = grid.length;
		int m = grid[0].length;
		int c = 0;
		ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (search(grid, i, j, word, 0)) {
					c++;
				}
			}
		}
		return c;
	}

	public static boolean search(char[][] arr, int r, int c, String word, int i) {
		if (i < word.length()) {
			if (r < 0 || r >= arr.length || c < 0 || c >= arr[0].length || arr[r][c] != word.charAt(i)) {
				return false;
			}
		}

		if (i == word.length() - 1)
			return true;

		return search(arr, r - 1, c - 1, word, i + 1) || search(arr, r - 1, c, word, i + 1)
				|| search(arr, r - 1, c + 1, word, i + 1) || search(arr, r, c - 1, word, i + 1)
				|| search(arr, r, c + 1, word, i + 1) || search(arr, r + 1, c - 1, word, i + 1)
				|| search(arr, r + 1, c, word, i + 1) || search(arr, r + 1, c + 1, word, i + 1);
	}

}

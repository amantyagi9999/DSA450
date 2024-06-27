package com.dsa;

import java.util.*;

public class CountStringsIn2D {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>(List.of("GOD", "ODG"));
		System.out.print(countStrings(2, 3, list, "GOD"));
	}

	public static int countStrings(int n, int m, ArrayList<String> grid, String s) {

		char[][] arr = new char[n][];
		for (int i = 0; i < grid.size(); i++) {
			char[] charr = grid.get(i).toCharArray();
			arr[i] = charr;
		}

		return patternSearch(arr, s);

	}

	static int patternSearch(char[][] grid, String word) {
		int c = 0;
		for (int row = 0; row < grid.length; row++) {
			for (int col = 0; col < grid[0].length; col++) {
				if (grid[row][col] == word.charAt(0))
					c = c + solve(grid, word, row, col, 0);
			}
		}
		return c;
	}

	static int solve(char[][] grid, String word, int r, int c, int index) {

		if (index == word.length() || r < 0 || r >= grid.length || c < 0 || c >= grid[0].length
				|| grid[r][c] != word.charAt(index))
			return 0;

		if (index == word.length() - 1)
			return 1;

		char ch = grid[r][c];
		grid[r][c] = '#';
		int ans = solve(grid, word, r + 1, c, index + 1) + solve(grid, word, r - 1, c, index + 1)
				+ solve(grid, word, r, c + 1, index + 1) + solve(grid, word, r, c - 1, index + 1);
		grid[r][c] = ch;

		return ans;

	}

}

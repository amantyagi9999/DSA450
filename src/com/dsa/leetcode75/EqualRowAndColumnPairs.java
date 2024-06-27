package com.dsa.leetcode75;

import java.util.*;

public class EqualRowAndColumnPairs {

	public static void main(String[] args) {
		int[][] grid = { { 3, 1, 2, 2 }, 
						 { 1, 4, 4, 5 }, 
						 { 2, 4, 2, 2 }, 
						 { 2, 4, 2, 2 } };
		System.out.print(equalPairs(grid));
	}

	public static int equalPairs(int[][] grid) {
		int n = grid.length;
		int pair = 0;

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				boolean flag = true;
				for (int k = 0; k < n; k++) {
					int a = grid[i][k];
					int b = grid[k][j];
					if (a == b)
						continue;
					else
						flag = false;
					break;

				}
				if (flag == true)
					pair++;

			}
		}

		return pair;

	}

}

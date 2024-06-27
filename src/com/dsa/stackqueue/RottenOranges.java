package com.dsa.stackqueue;

import java.util.*;

public class RottenOranges {

	public static void main(String[] args) {
		int[][] grid = { { 0, 1, 2 }, { 0, 1, 2 }, { 2, 1, 1 } };
		System.out.print(orangesRotting(grid));

	}

	public static int orangesRotting(int[][] grid) {
		int n = grid.length;
		int m = grid[0].length;
		int[][] visit = new int[n][m];
		Queue<Triple> q = new LinkedList<>();
		int fresh = 0;

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (grid[i][j] == 2) {
					q.add(new Triple(i, j, 0));
					visit[i][j] = 2;
				} else
					visit[i][j] = 0;
				if (grid[i][j] == 1)
					fresh++;

			}
		}

		int time = 0;
		int[] drow = { 1, 0, -1, 0 };
		int[] dcol = { 0, -1, 0, 1 };
		int count = 0;
		while (!q.isEmpty()) {
			Triple t = q.poll();
			int r = t.a;
			int c = t.b;
			int nt = t.d;
			time = Math.max(time, nt);

			for (int i = 0; i < 4; i++) {
				int row = r + drow[i];
				int col = c + dcol[i];

				if (row >= 0 && row < n && col >= 0 && col < m && visit[row][col] == 0 && grid[row][col] == 1) {
					q.add(new Triple(row, col, nt + 1));
					visit[row][col] = 2;
					count++;
				}
			}
		}

		if (count != fresh)
			return -1;

		return time;

	}

}

package com.dsa.stackqueue;

import java.util.*;

public class DistanceOfNearestCellHaving1 {

	public static void main(String[] args) {
		int[][] grid = { { 0, 1, 1, 0 }, { 1, 1, 0, 0 }, { 0, 0, 1, 1 } };
		nearest(grid);

	}

	public static int[][] nearest(int[][] grid) {
		int n = grid.length;
		int m = grid[0].length;
		int[][] ans = new int[n][m];
		boolean[][] visit = new boolean[n][m];
		Queue<Triple> q = new LinkedList<>();

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < m; j++) {
				if (grid[i][j] == 1) {
					visit[i][j] = true;
					q.add(new Triple(i, j, 0));
				}
			}
		}

		int[] dr = { 1, 0, -1, 0 };
		int[] dc = { 0, -1, 0, 1 };

		while (!q.isEmpty()) {
			Triple t = q.poll();
			int r = t.a;
			int c = t.b;
			int step = t.d;
			ans[r][c] = step;

			for (int i = 0; i < 4; i++) {
				int row = r + dr[i];
				int col = c + dc[i];
				if (row >= 0 && row < n && col >= 0 && col < m && !visit[row][col]) {
					visit[row][col] = true;
					q.add(new Triple(row, col, step + 1));
				}
			}

		}

		return ans;

	}

}

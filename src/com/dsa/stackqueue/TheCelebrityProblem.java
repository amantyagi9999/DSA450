package com.dsa.stackqueue;

import java.util.Stack;

public class TheCelebrityProblem {

	public static void main(String[] args) {
		int[][] M = { { 0, 1, 0 }, { 0, 0, 0 }, { 0, 1, 0 } };
		System.out.print(celebrity(M, 3));
	}

	static int celebrity(int M[][], int n) {
		Stack<Integer> st = new Stack<Integer>();
		for (int i = 0; i < n; i++) {
			st.push(i);
		}

		while (st.size() > 1) {
			int a = st.pop();
			int b = st.pop();
			if (knows(M, a, b))
				st.push(b);
			else
				st.push(a);

		}
		int candidate = st.pop();

		boolean rowcheck = false;
		int zerocount = 0;
		for (int i = 0; i < n; i++) {
			if (M[candidate][i] == 0)
				zerocount++;
		}

		if (zerocount == n) {
			rowcheck = true;
		}

		boolean colcheck = false;
		int onecount = 0;
		for (int i = 0; i < n; i++) {
			if (M[i][candidate] == 1)
				onecount++;
		}

		if (onecount == n - 1) {
			colcheck = true;
		}

		if (rowcheck && colcheck)
			return candidate;
		else
			return -1;

	}

	public static boolean knows(int[][] M, int a, int b) {
		return M[a][b] == 1 ? true : false;
	}

}

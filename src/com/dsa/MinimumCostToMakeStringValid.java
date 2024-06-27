package com.dsa;

import java.util.Stack;

public class MinimumCostToMakeStringValid {

	public static void main(String[] args) {
		System.out.print(findMinimumCost("{}}{}}"));
	}

	public static int findMinimumCost(String str) {
		int n = str.length();
		int[] ans = { Integer.MAX_VALUE };
		if (str.length() % 2 != 0)
			return -1;
		else {
			solve(0, 0, n, str, ans);
			if (ans[0] == Integer.MAX_VALUE)
				return -1;
			else
				return ans[0];
		}

	}

	public static void solve(int i, int change, int n, String str, int[] ans) {
		if (i == n) {
			if (isBalanced(str))
				ans[0] = Math.min(ans[0], change);
			return;
		}

		// not change
		solve(i + 1, change, n, str, ans);

		// when change
		if (str.charAt(i) == '{') {
			str = str.substring(0, i) + "}" + str.substring(i + 1);
		} else {
			str = str.substring(0, i) + "{" + str.substring(i + 1);
		}
		solve(i + 1, change + 1, n, str, ans);

	}

	public static boolean isBalanced(String str) {
		Stack<Character> st = new Stack<>();
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch == '{')
				st.push(ch);

			else {
				if (st.isEmpty())
					return false;
				char c = st.pop();

				if (ch == '}' && c == '{')
					continue;
				else
					return false;

			}
		}

		return st.isEmpty();
	}

}

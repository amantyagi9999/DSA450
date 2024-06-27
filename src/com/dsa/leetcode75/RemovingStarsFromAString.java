package com.dsa.leetcode75;

import java.util.Stack;

public class RemovingStarsFromAString {

	public static void main(String[] args) {
		System.out.print(removeStars("leet**cod*e"));
	}

	public static String removeStars(String s) {
		Stack<Character> st = new Stack<>();
		int n = s.length();
		int i = 0;
		while (i < n) {
			char ch = s.charAt(i);
			if (ch == '*') {
				if (!st.isEmpty()) {
					st.pop();
				}
			} else
				st.push(ch);

			i++;

		}

		StringBuilder sb = new StringBuilder();
		while (!st.isEmpty()) {
			sb.append(st.pop());
		}

		return sb.reverse().toString();

	}

}

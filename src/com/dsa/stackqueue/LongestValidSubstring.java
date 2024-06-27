package com.dsa.stackqueue;

import java.util.Stack;

public class LongestValidSubstring {

	public static void main(String[] args) {
		System.out.println(longestValidParentheses("(()((((())))"));
	}

	public static int longestValidParentheses(String str) {
		int n = str.length();
		Stack<Character> st = new Stack<Character>();
		int max = 0;
		int len = 0;
		for (int i = 0; i < n; i++) {

			char ch = str.charAt(i);
			if (ch == '(') {
				st.push(ch);
			} else {
				if (st.isEmpty()) {
					max = Math.max(len, max);
					len = 0;

				} else {
					char c = st.pop();
					if (ch == ')' && c == '(') {
						len = len + 2;
						max = Math.max(len, max);
					}
				}
			}

		}

		return max;

	}

	public static int longestValidParentheses2(String str) {
		Stack<Integer> st = new Stack<>();
		st.push(-1);
		int maxlength = 0;
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (ch == '(') {

				st.push(i);

			} else {

				st.pop();

				if (st.isEmpty())

				{

					st.push(i);

				}

				else

				{

					maxlength = Math.max(maxlength, i - st.peek());

				}

			}

		}

		return maxlength;

	}

}

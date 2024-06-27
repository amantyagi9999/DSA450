package com.dsa.backtrack;

import java.util.*;

public class GenerateAllValidStrings {

	public static void main(String[] args) {
		String str = "()())()";
		System.out.print(minRemovaltoMakeStringValid(str));
	}

	public static ArrayList<String> minRemovaltoMakeStringValid(String s) {
		ArrayList<String> res = new ArrayList<>();

		if (s == null)
			return res;

		Set<String> visited = new HashSet<>();
		Queue<String> q = new LinkedList<>();
		q.add(s);
		visited.add(s);
		boolean found = false;
		while (!q.isEmpty()) {
			s = q.poll();
			if (isValid(s)) {
				res.add(s);
				found = true;
			}
			if (found)
				continue;

			for (int i = 0; i < s.length(); i++) {
				char ch = s.charAt(i);
				if (ch != '(' || ch != ')')
					continue;
				String t = s.substring(0, i) + s.substring(i + 1);

				if (!visited.contains(t)) {
					q.add(t);
					visited.add(t);
				}
			}
		}
		return res;

	}

	public static boolean isValid(String str) {
		Stack<Character> st = new Stack<>();
		String s = "";
		for (int i = 0; i < str.length(); i++) {
			char curr = str.charAt(i);
			if (curr == '(') {
				st.push(curr);
			} else if (curr == ')') {
				if (st.isEmpty())
					return false;
				else if (curr == ')' && st.peek() == '(') {
					st.pop();
				}
			} else {
				s = s + curr;
			}
		}
		return st.isEmpty() ? true : false;
	}

}

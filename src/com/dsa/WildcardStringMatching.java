package com.dsa;

public class WildcardStringMatching {

	public static void main(String[] args) {
		System.out.print(match("ge?ks*", "geeksforgeeks"));
	}

	static boolean match(String wild, String pattern) {
		int n = pattern.length();
		int m = wild.length();
		return solve(m - 1, wild, n - 1, pattern);
	}

	public static boolean solve(int i, String pat, int j, String s) {
		if (i < 0 && j < 0)
			return true;
		if (i < 0 && j >= 0)
			return false;
		if (i >= 0 && j < 0)
			return isAllStar(pat, i) ? true : false;

		if (s.charAt(j) == pat.charAt(i) || pat.charAt(i) == '?')
			return solve(i - 1, pat, j - 1, s);
		else {
			if (pat.charAt(i) == '*')
				return solve(i - 1, pat, j, s) || solve(i, pat, j - 1, s);
			else
				return false;
		}

	}

	public static boolean isAllStar(String pat, int i) {
		for (int j = 0; j <= i; j++) {
			if (pat.charAt(j) != '*')
				return false;
		}
		return true;
	}

}

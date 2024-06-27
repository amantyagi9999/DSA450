package com.dsa.dp;

public class PalindromePartitioningll {

	public static void main(String[] args) {
		System.out.print(minimumCuts("rohit"));
	}

	public static int minimumCuts(String str) {
		int n = str.length();
		return solve(0, n, str, "")-1;

	}

	public static int solve(int i, int n, String str, String temp) {
		if (i == n)
			return 0;

		int mincost = Integer.MAX_VALUE;

		for (int j = i; j < n; j++) {
			if (palindrome(str.substring(i, j + 1))) {
				int cost = 1 + solve(j + 1, n, str, temp);
				mincost = Math.min(mincost, cost);
			}
		}

		return mincost;

	}

	public static boolean palindrome(String str) {
		int s = 0;
		int e = str.length() - 1;
		while (s <= e) {
			if (str.charAt(s) != str.charAt(e)) {
				return false;
			}
			s++;
			e--;

		}
		return true;
	}

}

package com.dsa;

public class MinimumCharactersForPalindrome {

	public static void main(String[] args) {
		System.out.print(countMin("geeks"));
		// dadsanasdad

	}

	static int countMin(String str) {

		int start = 0;
		int end = str.length() - 1;
		int ans = 0;
		int trim = end;

		while (start < end) {
			if (str.charAt(start) == str.charAt(end)) {
				start++;
				end--;
			} else {
				start = 0;
				ans++;
				end = --trim;
			}
		}

		return ans;

	}

}

package com.dsa;

public class LongestPalindromicSubstring {

	public static void main(String[] args) {
		System.out.print(longestPalinSubstring("abaaba"));

	}

	public static String longestPalinSubstring(String str) {
		int start = 0;
		int end = 0;
		int len = 0;

		for (int i = 0; i < str.length(); i++) {
			for (int j = i; j < str.length(); j++) {
				String sub = str.substring(i, j+1);
				if (isPalindrome(sub)) {
					if (j - i + 1 > len) {
						len = j - i + 1;
						start = i;
						end = j;
					}
				}
			}
		}

		return str.substring(start, end+1);

	}

	public static boolean isPalindrome(String sub) {
		int i = 0;
		int j = sub.length() - 1;

		while (i < j) {
			if (sub.charAt(i) != sub.charAt(j))
				return false;

			i++;
			j--;
		}
		return true;
	}

}

package com.dsa.leetcode75;

public class ReverseVowelsOfAString {

	public static void main(String[] args) {
		System.out.print(reverseVowels("a a"));
	}

	public static String reverseVowels(String s) {
		int n = s.length();
		char[] arr = s.toCharArray();
		StringBuilder str = new StringBuilder();

		for (int i = 0; i < n; i++) {
			char ch = arr[i];
			if (ch == 'a' || ch == 'A' || ch == 'e' || ch == 'E' || ch == 'i' || ch == 'I' || ch == 'o' || ch == 'O'
					|| ch == 'u' || ch == 'U') {
				str = str.append(ch);
				arr[i] = '/';
			}

		}

		String revstr = str.reverse().toString();
		int index = 0;
		for (int i = 0; i < n; i++) {
			if (arr[i] == '/') {
				arr[i] = revstr.charAt(index);
				index++;
			}

		}

		return new String(arr);

	}

}

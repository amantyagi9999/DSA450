package com.dsa;

public class CountPalindromeWordsInAString {

	public static void main(String[] args) {
		System.out.print(countNumberOfPalindromeWords("Nitin and I are good friends"));

	}

	public static int countNumberOfPalindromeWords(String s) {
		String[] strarr = s.split(" ");
		int c = 0;
		for (String st : strarr) {
			if (isPalindrome(st.toLowerCase()))
				c++;
		}
		return c + 1;
	}

	public static boolean isPalindrome(String str) {
		int i = 0;
		int j = str.length() - 1;

		while (i <= j) {
			if (str.charAt(i) != str.charAt(j))
				return false;

			i++;
			j--;
		}
		return true;
	}

}

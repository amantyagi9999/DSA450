package com.dsa.dp;

public class GreatestCommonDivisorOfStrings {

	public static void main(String[] args) {
		System.out.print(gcdOfStrings("abcd", "xyz"));
	}

	public static String gcdOfStrings(String str1, String str2) {
		int n = str1.length();
		int m = str2.length();
		int j = 0;

		String s = str1 + str2;
		String t = str2 + str1;

		if (!s.equals(t))
			return "";

		int commonlen = gcd(n, m);

		return str1.substring(0, commonlen);
	}

	public static int gcd(int x, int y) {
		if (y == 0)
			return x;
		else
			return gcd(y, x % y);
	}

}

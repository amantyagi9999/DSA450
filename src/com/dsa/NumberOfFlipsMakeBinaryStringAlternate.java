package com.dsa;

public class NumberOfFlipsMakeBinaryStringAlternate {

	public static void main(String[] args) {
		System.out.print(makeBeautiful("00000"));
	}

	public static int makeBeautiful(String str) {
		return Math.min(beautiful(str, '0'), beautiful(str, '1'));
	}

	public static int beautiful(String str, char ch) {

		int flip = 0;

		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i) != ch)
				flip++;

			ch = flip(ch);
		}
		return flip;
	}

	public static char flip(char ch) {
		return ch == '1' ? '0' : '1';
	}

}

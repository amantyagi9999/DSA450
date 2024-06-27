package com.dsa;

public class RomanNumeralToInteger {

	public static void main(String[] args) {
		System.out.print(romanToDecimal("XII"));
	}

	public static int romanToDecimal(String str) {

		int n = str.length();
		int ans = 0;
		for (int i = 0; i < n; i++) {
			char ch = str.charAt(i);
			if (i != n - 1 && getIntVal(ch) < getIntVal(str.charAt(i + 1))) {
				ans = ans - getIntVal(ch);
			} else
				ans = ans + getIntVal(ch);

		}
		return ans;
	}

	public static int getIntVal(char ch) {
		switch (ch) {
		case 'I':
			return 1;
		case 'V':
			return 5;
		case 'X':
			return 10;
		case 'L':
			return 50;
		case 'C':
			return 100;
		case 'D':
			return 500;
		case 'M':
			return 1000;
		}
		return 0;
	}

}

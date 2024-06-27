package com.dsa.greedy;

import java.util.Arrays;

public class MinimumSumOfTwoNumbersFormedFromDigitsOfAnArray {

	public static void main(String[] args) {
		int[] arr = { 6, 1, 2, 4, 3 };
		System.out.print(getMinimumSum(arr, arr.length));
	}

	public static String addTwoStrings(StringBuilder firstNum, StringBuilder secondNum) {
		StringBuilder ans = new StringBuilder("");
		int firstPtr = firstNum.length() - 1, secondPtr = secondNum.length() - 1;
		int carry = 0;
		while (firstPtr >= 0 || secondPtr >= 0 || carry > 0) {
			int sum = 0;
			if (firstPtr >= 0) {
				sum += firstNum.charAt(firstPtr) - '0';
				firstPtr--;
			}

			if (secondPtr >= 0) {
				sum += secondNum.charAt(secondPtr) - '0';
				secondPtr--;
			}
			sum += carry;
			int lastDigit = sum % 10;
			carry = sum / 10;
			ans.append((char) ('0' + lastDigit));

		}
		ans = ans.reverse();

		for (int i = 0; i < (int) ans.length(); i++) {
			if (ans.charAt(i) > '0') {
				return ans.substring(i);
			}
		}
		return new String("0");
	}

	public static String getMinimumSum(int[] arr, int n) {
		Arrays.sort(arr);
		StringBuilder firstNum = new StringBuilder("");
		StringBuilder secondNum = new StringBuilder("");
		for (int i = 0; i < n; i++) {
			if (i % 2 == 0) {
				firstNum.append((char) ('0' + arr[i]));
			}
			else {
				secondNum.append((char) ('0' + arr[i]));
			}
		}

		String finalAns = addTwoStrings(firstNum, secondNum);
		return finalAns;

	}

}

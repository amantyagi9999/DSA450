package com.dsa.dp;

public class MaximumDifferenceZerosAndOnes {

	public static void main(String[] args) {
		System.out.print(maximumDifference("11000Minimum Cost to Buy Rice"));

	}

	public static int maximumDifference(String str) {

		int n = str.length();
		int zeros = 0;
		int max = 0;
		for (int i = 0; i < n; i++) {
			if (str.charAt(i) == '0')
				zeros++;
			else {
				max = Math.max(max, zeros);
				zeros = Math.max(0, --zeros);

			}

		}

		return Math.max(max, zeros);
	}

}

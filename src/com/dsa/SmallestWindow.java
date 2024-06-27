package com.dsa;

public class SmallestWindow {

	public static void main(String[] args) {
		System.out.print(smallestWindow("mpsbqedzsqyskjqydomdanqfmtqri", "rrbqrnbbzyijnwfnimshbjimbfe"));

	}

	public static String smallestWindow(String s, String x) {

		int l1 = s.length();
		int l2 = x.length();

		int[] strarr = new int[256];
		int[] patarr = new int[256];

		for (int i = 0; i < l2; i++)
			patarr[x.charAt(i)]++;

		int startIndex = -1;
		int min = Integer.MAX_VALUE;
		int count = 0;
		int j = 0;

		for (int i = 0; i < l1; i++) {
			strarr[s.charAt(i)]++;

			if (strarr[s.charAt(i)] <= patarr[s.charAt(i)])
				count++;

			if (count == l2) {

				while (strarr[s.charAt(j)] > patarr[s.charAt(j)] || patarr[s.charAt(j)] == 0) {
					if (strarr[s.charAt(j)] > patarr[s.charAt(j)])
						strarr[s.charAt(j)]--;

					j++;
				}
				int size = i - j + 1;

				if (min > size) {
					min = size;
					startIndex = j;
				}
			}

		}

		return (min == Integer.MAX_VALUE) ? "-1" : s.substring(startIndex, startIndex + min);

	}

}

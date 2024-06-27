package com.dsa;

import java.util.Arrays;

public class LongestCommonPrefix {

	public static void main(String[] args) {
		String[] arr = { "applejuice", "applepie", "apple" };
		System.out.print(longestCommonPrefix(arr, arr.length));

	}

	public static String longestCommonPrefix(String[] arr, int n) {
		if (arr == null || arr.length == 0)
			return "";

		Arrays.sort(arr);
		StringBuilder prefix = new StringBuilder();

		for (int i = 0; i < arr[0].length(); i++) {
			boolean match = true;

			for (int j = 1; j < n; j++) {
				if (arr[j].length() <= i || arr[j].charAt(i) != arr[0].charAt(i)) {
					match = false;
					break;
				}
			}

			if (match)
				prefix.append(arr[0].charAt(i));
			else
				break;
		}

		return prefix.toString();

	}

}

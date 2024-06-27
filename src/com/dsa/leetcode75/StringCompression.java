package com.dsa.leetcode75;

public class StringCompression {

	public static void main(String[] args) {
		char[] chars = { 'a', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b', 'b' };
		System.out.print(compress(chars));
	}

	public static int compress(char[] arr) {
		int i = 0;
		int res = 0;
		while (i < arr.length) {
			int groupLength = 1;
			while (i + groupLength < arr.length && arr[i + groupLength] == arr[i])
				groupLength++;

			arr[res++] = arr[i];
			;
			if (groupLength > 1) {
				for (char c : Integer.toString(groupLength).toCharArray())
					arr[res++] = c;
			}

			i = i + groupLength;
		}

		return res;

	}

}

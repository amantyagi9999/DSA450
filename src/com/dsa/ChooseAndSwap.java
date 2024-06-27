package com.dsa;

import java.util.Arrays;

public class ChooseAndSwap {

	public static void main(String[] args) {
		System.out.print(chooseandswap("zzxx"));
	}

	static String chooseandswap(String A) {
		char[] chrarr = A.toCharArray();
		int n = A.length();
		int[] arr = new int[26];
		Arrays.fill(arr, -1);

		// store first index of every char
		for (int i = 0; i < n; i++) {
			if (arr[A.charAt(i) - 'a'] == -1)
				arr[A.charAt(i) - 'a'] = i;
		}

		int i, j = 0;

		for (i = 0; i < n; i++) {
			boolean flag = false;

			for (j = 0; j < chrarr[i] - 'a'; j++) {
				if (arr[j] > arr[chrarr[i] - 'a']) {
					flag = true;
					break;
				}

			}
			if (flag)
				break;
		}

		if (i < n - 1) {
			char c1 = chrarr[i];
			char c2 = (char) (j + 'a');

			for (i = 0; i < n; i++) {
				if (chrarr[i] == c1)
					chrarr[i] = c2;
				else if (chrarr[i] == c2)
					chrarr[i] = c1;
			}

		}

		return new String(chrarr);

	}

}

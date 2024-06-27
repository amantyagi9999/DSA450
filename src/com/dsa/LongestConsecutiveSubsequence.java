package com.dsa;

import java.util.Arrays;

public class LongestConsecutiveSubsequence {

	public static void main(String[] args) {
		int[] arr = { 4};
		System.out.print(findLongestConseqSubseq(arr, arr.length));

	}

	static int findLongestConseqSubseq(int arr[], int n) {

		Arrays.sort(arr);
		int c = 1;
		int max = 1;
		int i = 0;
		for (i = 0; i < n - 1; i++) {
			if (arr[i + 1] - arr[i] == 1)
				c++;
			else if (arr[i + 1] - arr[i] == 0)
				continue;
			else {
				c = 1;

			}
			max = Math.max(max, c);

		}

		return max;

	}

}

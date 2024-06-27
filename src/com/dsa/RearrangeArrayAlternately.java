package com.dsa;

public class RearrangeArrayAlternately {

	public static void main(String[] args) {
		long[] arr = { 1, 2, 3, 4, 5, 6 };

		rearrange(arr, arr.length);

	}

	public static void rearrange(long[] arr, int n) {
		long max = arr[n - 1]+1;

		int i = 0;
		int j = n - 1;
		for (int k = 0; k < n; k++) {
			if (k % 2 == 0) {
				arr[k] = arr[k] + (arr[j] % max) * max;
				j--;
			} else {
				arr[k] = arr[k] + (arr[i] % max) * max;
				i++;
			}
		}

		for (int k = 0; k < n; k++) {
			arr[k] /= max;
		}
	}

}

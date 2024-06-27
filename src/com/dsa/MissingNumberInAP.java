package com.dsa;

public class MissingNumberInAP {

	public static void main(String[] args) {
		int[] arr = { 1, 4, 10 };
		System.out.print(missingNumber(arr, arr.length));
	}

	public static int missingNumber(int[] arr, int n) {
		if (n == 0 || n == 1)
			return -1;

		int diff = arr[1] - arr[0];
		if (arr[1] - arr[0] > arr[2] - arr[1])
			diff = arr[2] - arr[1];

		for (int i = 0; i < n - 1; i++) {
			if (arr[i + 1] - arr[i] != diff)
				return arr[i] + diff;
		}

		return 0;

	}

}

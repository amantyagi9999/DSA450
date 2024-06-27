package com.dsa;

public class MergeWithoutExtraSpace {

	public static void main(String[] args) {
		long[] a1 = { 1, 3, 5, 7 };
		long[] a2 = { 0, 2, 6, 8, 9 };
		merge(a1, a2, a1.length, a2.length);

	}

	public static void merge(long arr1[], long arr2[], int n, int m) {
		int i = 0;
		int j = 0;
		n = n - 1;

		while (n >= 0 && j < m) {
			if (arr1[n] > arr2[j]) {
				long temp = arr1[n];
				arr1[n] = arr2[j];
				arr2[j] = temp;
				n--;
				j++;

			} else {
				n--;
				j++;
			}

		}

		for (long in : arr1)
			System.out.print(in + " ");

		for (long in : arr2)
			System.out.print(in + " ");
	}

}

package com.dsa;

public class Sort0and1 {

	public static void main(String[] args) {
		int[] arr = { 0, 1, 1, 0, 1, 0, 0 };
		sort0and1(arr.length, arr);

		for (int i : arr)
			System.out.print(i + " ");
	}

	public static void sort0and1(int n, int[] A) {
		int i = 0;
		int j = n - 1;

		while (i < j) {
			if (A[i] == 1) {
				if (A[j] != 1) {
					A[j] = A[j] + A[i];
					A[i] = A[j] - A[i];
					A[j] = A[j] - A[i];
				}
				j--;
			} else
				i++;

		}

	}

}

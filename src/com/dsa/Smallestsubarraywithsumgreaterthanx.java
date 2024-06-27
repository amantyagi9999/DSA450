package com.dsa;

public class Smallestsubarraywithsumgreaterthanx {

	public static void main(String[] args) {
		int[] arr = { 2, 3, 1, 2, 4, 3 };
		System.out.print(smallestSubWithSum(arr, arr.length, 7));

	}

	public static int smallestSubWithSum(int a[], int n, int x) {
		int sum = 0;
		int min = Integer.MAX_VALUE;
		int j = 0;
		for (int i = 0; i < n; i++) {
			sum = sum + a[i];
			while (j < n && sum > x) {
				sum = sum - a[j];
				min = Math.min(min, i - j + 1);

				j++;
			}
		}
		return min == Integer.MAX_VALUE ? 0 : min;

	}

}

package com.dsa;

public class ProductOfArrayExceptSelf {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5 };
		getProductArrayExceptSelf2(arr);
	}

	public static int[] getProductArrayExceptSelf(int[] arr) {
		int n = arr.length;
		int[] left = new int[n];
		int[] right = new int[n];
		int[] prod = new int[n];

		left[0] = 1;
		right[n - 1] = 1;

		for (int i = 1; i < n; i++) {
			left[i] = arr[i - 1] * left[i - 1];
		}

		for (int i = n - 2; i >= 0; i--) {
			right[i] = arr[i + 1] * right[i + 1];
		}

		for (int i = 0; i < n; i++) {
			prod[i] = left[i] * right[i];
		}

		for (int i : prod)
			System.out.print(i + " ");

		return prod;
	}

	public static int[] getProductArrayExceptSelf2(int[] arr) {
		int MOD = 1000000007;
		int n = arr.length;
		int[] output = new int[n];
		if (n < 1)
			return output; // edge case

		int product = 1;
		for (int i = 0; i < n; i++) {
			output[i] = (int) (((long) product * arr[i]) % MOD);
		}

		int products = 1;

		for (int i = n - 1; i > 0; i--) {
			output[i] = (int) (((long) output[i - 1] * products) % MOD);
			products = (int) (((long) products * arr[i]) % MOD);
		}

		output[0] = products;
		return output;
	}

}

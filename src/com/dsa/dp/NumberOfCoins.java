package com.dsa.dp;

public class NumberOfCoins {

	public static void main(String[] args) {
		int[] arr = { 25, 10, 5 };
		System.out.print(minCoins(arr, 3, 30));
	}

	public static int minCoins(int arr[], int M, int V) {
		return solve(arr, M - 1, V);
	}

	public static int solve(int[] arr, int i, int amount) {

		if (i == 0) {
			if (amount % arr[i] == 0)
				return amount / arr[i];
			else
				return 0;
		}

		int nottake = solve(arr, i - 1, amount);
		int take = Integer.MAX_VALUE;
		if (arr[i] <= amount)
			take = 1 + solve(arr, i, amount - arr[i]);

		return Math.min(take, nottake);
	}

}

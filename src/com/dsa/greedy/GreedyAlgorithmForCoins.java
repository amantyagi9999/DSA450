package com.dsa.greedy;

public class GreedyAlgorithmForCoins {

	public static void main(String[] args) {
		System.out.print(minimumCoins(70));

	}

	public static int minimumCoins(int v) {
		int[] arr = { 1000, 500, 100, 50, 20, 10, 5, 2, 1 };
		int coin = 0;

		for (int i = 0; i < arr.length; i++) {
			int count = 0;

			if (v >= arr[i]) {
				count = v / arr[i];
				coin = coin + count;
				v = v - count * arr[i];
			}
		}
		return coin;

	}

}

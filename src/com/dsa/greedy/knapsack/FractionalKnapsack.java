package com.dsa.greedy.knapsack;

import java.util.Arrays;

public class FractionalKnapsack {

	public static void main(String[] args) {
		int value[] = { 60, 100, 120 };
		int weight[] = { 10, 20, 30 };
		Item i1 = new Item(value[0], weight[0]);
		Item i2 = new Item(value[1], weight[1]);
		Item i3 = new Item(value[2], weight[2]);

		Item[] arr = { i1, i2, i3 };
		System.out.print(fractionalKnapsack(50, arr, arr.length));

	}

	static double fractionalKnapsack(int w, Item arr[], int n) {
		Arrays.sort(arr, new ItemComparator());
		int currw = 0;
		double ans = 0d;

		for (int i = 0; i < n; i++) {
			if (arr[i].weight + currw < w) {
				currw = currw + arr[i].weight;
				ans = ans + arr[i].value;
			} else {
				int remain = w - currw;
				ans = ans + ((double) arr[i].value / (double) arr[i].weight) * (double) remain;
				break;
			}
		}

		return ans;

	}

}

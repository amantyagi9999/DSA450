package com.dsa.greedy;

import java.util.*;

public class MinimumAndMaximumCostToBuyNCandies {

	public static void main(String[] args) {
		int[] arr = { 9, 8, 2, 6, 4 };
		System.out.print(minimumCost(arr, arr.length, 2));
		System.out.print(maximumCost(arr, arr.length, 2));
	}

	public static long minimumCost(int[] cost, int n, int k) {
		Arrays.sort(cost);
		int mincost = 0;

		for (int i = 0; i < n; i++) {
			mincost = mincost + cost[i];
			n = n - k;
		}
		return mincost;
	}

	public static long maximumCost(int[] cost, int n, int k) {
		Arrays.sort(cost);
		int maxcost = 0;
		int index = n - 1;
		for (int i = 0; i < n; i++) {
			maxcost = maxcost + cost[index];
			n = n - k;
			index--;
		}
		return maxcost;
	}

}

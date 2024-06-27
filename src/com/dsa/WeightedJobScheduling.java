package com.dsa;

import java.util.*;

public class WeightedJobScheduling {

	public static void main(String[] args) {
		int[] start = { 1, 2, 3, 3 };
		int[] end = { 3, 4, 5, 6 };
		int[] profit = { 50, 10, 40, 70 };
		System.out.print(findMaxProfit(start, end, profit));
	}

	public static long findMaxProfit(int[] start, int[] end, int[] profit) {
		int maxProfit = 0;
		int[][] time = new int[start.length][3];

		for (int i = 0; i < start.length; i++) {
			time[i][0] = start[i];
			time[i][1] = end[i];
			time[i][2] = profit[i];
		}

		Arrays.sort(time, new Comparator<int[]>() {
			public int compare(int[] a1, int[] a2) {
				return a1[1] - a2[1];
			}
		});

		return maxProfitHelper(0, time, Integer.MIN_VALUE, Integer.MIN_VALUE);
	}

	public static long maxProfitHelper(int i, int[][] time, int prevstart, int prevend) {
		if (i == time.length)
			return 0;

		long take = 0;
		long nottake = 0;

		if (prevstart < time[i][0] && prevend <= time[i][0]) {
			take = time[i][2] + maxProfitHelper(i + 1, time, time[i][0], time[i][1]);
		}

		nottake = maxProfitHelper(i + 1, time, prevend, prevstart);

		return Math.max(take, nottake);

	}

}

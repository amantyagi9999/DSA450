package com.dsa.greedy;

import java.util.*;

public class MaximumTrainsForStoppageProvided {

	public static void main(String[] args) {
		int[][] train = { { 950, 1005, 1 }, { 1000, 1030, 1 }, { 1015, 1030, 1 }, { 1200, 1205, 1 },
				{ 1215, 1230, 2 } };

		System.out.print(maxStop(train, train.length, 2));

	}

	public static int maxStop(int[][] trains, int n, int m) {
		int train = 0;
		Arrays.sort(trains, (a, b) -> a[1] - b[1]);

		int[] platform = new int[m + 1];
		for (int i = 0; i < n; i++) {
			int plat = trains[i][2];
			if (platform[plat] <= trains[i][0]) {
				platform[plat] = trains[i][1];
				train++;
			}
		}

		return train;
	}

}

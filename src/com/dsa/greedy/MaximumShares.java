package com.dsa.greedy;

import java.util.Arrays;

public class MaximumShares {

	public static void main(String[] args) {
		int[] arr = { 660987684, 781638214, 631318704, 574347139, 713315887, 598766753, 500974259, 938071650, 868233314,
				695832694, 44777155, 756926436, 411311417, 793056814, 432121511, 2872356, 495537518, 336613515,
				139363677, 95518964, 203029312, 47110463, 262791463, 952992542, 862967000, 28573700, 875172162,
				888434303, 227699558 };
		// int[] arr = { 1, 2, 3 };
		System.out.print(max_shares(970918886, arr.length, arr));
	}

	public static int max_shares2(int k, int n, int[] shares) {

		int ans = 0;

		int[][] days = new int[n][];

		for (int i = 0; i < n; i++) {
			days[i] = new int[] { shares[i], i + 1 };
		}

		// Sorting the days.
		Arrays.sort(days, (a, b) -> a[0] - b[0]);

		for (int i = 0; i < n; i++) {
			if (k <= 0) {
				break;
			}
			ans += Math.min(k / days[i][0], days[i][1]);
			k -= Math.min(k / days[i][0], days[i][1]) * days[i][0];
		}
		return ans;

	}

	public static int max_shares(int k, int n, int[] shares) {
		int share = 0;
		int[][] days = new int[n][];

		for (int i = 0; i < n; i++) {
			days[i] = new int[] { shares[i], i + 1 };
		}

		Arrays.sort(days, (a, b) -> a[0] - b[0]);

		for (int i = 0; i < n; i++) {

			for (int j = 0; j < days[i][1]; j++) {

				k = k - days[i][0];

				if (k >= 0) {
					share++;

				} else
					break;

			}
			if (k < 0)
				break;

		}
		return share;
	}

}

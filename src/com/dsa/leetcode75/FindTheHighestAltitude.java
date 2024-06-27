package com.dsa.leetcode75;

public class FindTheHighestAltitude {

	public static void main(String[] args) {
		int[] gain = { 44, 32, -9, 52, 23, -50, 50, 33, -84, 47, -14, 84, 36, -62, 37, 81, -36, -85, -39, 67, -63, 64,
				-47, 95, 91, -40, 65, 67, 92, -28, 97, 100, 81 };

		System.out.print(largestAltitude(gain));
	}

	public static int largestAltitude(int[] gain) {
		int max = 0;
		int n = gain.length;
		int[] newgain = new int[n + 1];
		newgain[0] = 0;
		for (int i = 0; i < n; i++) {
			newgain[i + 1] = newgain[i] + gain[i];
			max = Math.max(newgain[i], max);
		}
		return Math.max(max, newgain[n]);
	}

}

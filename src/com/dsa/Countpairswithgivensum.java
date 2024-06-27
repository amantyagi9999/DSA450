package com.dsa;

import java.util.*;

public class Countpairswithgivensum {

	public static void main(String[] args) {
		int[] arr = { 1, 5, 7, 1 };
		System.out.print(getPairsCount(arr, arr.length, 6));

	}

	static int getPairsCount(int[] arr, int n, int k) {
		int c = 0;
		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < n; i++) {
			int rem = k - arr[i];
			if (!map.containsKey(rem))
				map.put(rem, 0);
			else
				c++;
		}
		return c;
	}

}

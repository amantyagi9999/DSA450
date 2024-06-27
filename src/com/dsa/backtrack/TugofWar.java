package com.dsa.backtrack;

import java.util.*;

public class TugofWar {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(10, 1, 2, 5));
		System.out.print(tugOfWar(arr, arr.size()));
	}

	public static int tugOfWar(ArrayList<Integer> arr, int n) {
		int t1 = 0;
		int t2 = 0;
		if (n % 2 == 0)
			t1 = n / 2;
		else
			t1 = (n - 1) / 2;

		t2 = n - t1;
		return backtrack(0, n, arr, t1, t2, 0, 0);
	}

	public static int backtrack(int i, int n, ArrayList<Integer> arr, int t1, int t2, int ts1, int ts2) {
		if (t1 < 0 || t2 < 0)
			return Integer.MAX_VALUE;
		if (t1 == 0 && t2 == 0)
			return Math.abs(ts1 - ts2);

		int ct1 = backtrack(i + 1, n, arr, t1 - 1, t2, ts1 + arr.get(i), ts2);
		int ct2 = backtrack(i + 1, n, arr, t1, t2 - 1, ts1, ts2 + arr.get(i));
		return Math.min(ct1, ct2);
	}

}

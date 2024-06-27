package com.dsa;

import java.util.*;

public class ArraySubsetofanotherarray {

	public static void main(String[] args) {
		long a1[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
		long a2[] = { 1, 2, 3, 1 };

		System.out.print(isSubset(a1, a2, a1.length, a2.length));

	}

	public static String isSubset(long a1[], long a2[], long n, long m) {
		Map<Long, Long> map = new HashMap<Long, Long>();

		for (int i = 0; i < n; i++) {
			map.put(a1[i], map.getOrDefault(a1[i], 0l) + 1);
		}

		for (int i = 0; i < m; i++) {
			if (map.containsKey(a2[i])) {
				if (map.get(a2[i]) == 0)
					return "No";
				map.put(a2[i], map.get(a2[i]) - 1);
			}

			else
				return "No";
		}

		return "Yes";

	}

}

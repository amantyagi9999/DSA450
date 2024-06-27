package com.dsa;

import java.util.*;

public class LargestSubarrayWithZeroSum {

	public static void main(String[] args) {
		int A[] = { -1, 1, -1, 1 };
		System.out.print(maxLen(A, A.length));
	}

	static int maxLen(int arr[], int n) {

		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		int prefix = 0;
		int ans = 0;

		for (int i = 0; i < n; i++) {
			prefix = prefix + arr[i];

			if (prefix == 0)
				ans = i + 1;

			if (map.containsKey(prefix)) {
				int max = i - map.get(prefix);
				ans = Math.max(ans, max);
			} else

				map.put(prefix, i);

		}
		return ans;

	}

}

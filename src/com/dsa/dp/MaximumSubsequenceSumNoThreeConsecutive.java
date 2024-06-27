package com.dsa.dp;

import java.util.ArrayList;
import java.util.List;

public class MaximumSubsequenceSumNoThreeConsecutive {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(6, 3, 3, 2));
		System.out.print(maxSum(arr, arr.size()));
	}

	public static int maxSum(ArrayList<Integer> a, int n) {
		return solve(0, 2, n, a);
	}

	public static int solve(int i, int reach, int n, ArrayList<Integer> a) {
		if (i == n)
			return 0;

		if (reach > 0) {
			int take = a.get(i) + solve(i + 1, reach - 1, n, a);
			int nottale = solve(i + 1, 2, n, a);
			return Math.max(take, nottale);
		}

		return solve(i + 1, 2, n, a);

	}

	public static int maxSum2(ArrayList<Integer> arr, int n) {
		int dp[][] = new int[n][3];
		dp[0][0] = 0;
		dp[0][1] = arr.get(0);
		dp[0][2] = arr.get(0);
		for (int i = 1; i < n; i++) {
			for (int reach = 0; reach <= 2; reach++) {
				if (reach > 0) {
					int take = arr.get(i) + dp[i - 1][reach - 1];
					int notTake = 0 + dp[i - 1][2];

					dp[i][reach] = Math.max(take, notTake);
				} else {
					dp[i][reach] = dp[i - 1][2];
				}
			}
		}
		return dp[n - 1][2];
	}

}

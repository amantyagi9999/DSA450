package com.dsa;

import java.util.*;

public class CityofHappyPeople {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int solve(int i, ArrayList<Integer> happiness, int n, int a, int b, int sum, int[][] dp, int neg) {
		if (i == n) {
			if (sum >= a && sum <= b)
				return 1;
			return 0;
		}

		if (dp[i][sum + neg] != -1)
			return dp[i][sum + neg];

		int take = solve(i + 1, happiness, n, a, b, sum + happiness.get(i), dp, neg);
		int nottake = solve(i + 1, happiness, n, a, b, sum, dp, neg);

		return dp[i][sum + neg] = take + nottake;

	}

	public static int makeHappyGroup(ArrayList<Integer> happiness, int n, int a, int b) {
		int pos = 0;
		int neg = 0;
		for (int e : happiness) {
			if (e > 0)
				pos = pos + e;
			else
				neg = neg + e;
		}

		neg = Math.abs(neg);
		int[][] dp = new int[n][pos + neg + 1];
		for (int[] row : dp)
			Arrays.fill(row, -1);

		return solve(0, happiness, n, a, b, 0, dp, neg);
	}

}

package com.dsa.dp;

public class LongestSubsequenceWithDifferenceOne {

	public static void main(String[] args) {
		int[] nums = { 2, 1, 3, 4, 5 };
		System.out.print(longestSubsequence(nums));
	}

	public static int longestSubsequence(int[] nums) {
		int n = nums.length;
		return solve(0, -1, n, nums);
	}

	public static int solve(int i, int prev, int n, int[] nums) {
		if (i >= n)
			return 0;

		int exclude = solve(i + 1, prev, n, nums);

		int include = 0;
		if (prev == -1 || Math.abs(nums[prev] - nums[i]) == 1)
			include = Math.max(include, 1 + solve(i + 1, i, n, nums));

		return Math.max(exclude, include);

	}

}

package com.dsa.leetcode75;

public class FindPivotIndex {

	public static void main(String[] args) {
		int[] nums = { -1, -1, 0, 1, 1, 0 };
		System.out.print(pivotIndex(nums));
	}

	public static int pivotIndex(int[] nums) {
		int n = nums.length;
		if (n == 0)
			return -1;

		int leftsum = 0;
		int rightsum = 0;

		for (int i : nums)
			rightsum += i;

		for (int i = 0; i < n; i++) {
			rightsum -= nums[i];
			if (leftsum == rightsum)
				return i;
			leftsum = leftsum + nums[i];
		}

		return -1;

	}

}

package com.dsa.backtrack;

public class PartitionToKEqualSumSubsets {

	public static void main(String[] args) {
		int[] arr = { 4, 3, 1, 3, 4, 3, 1, 2 };
		System.out.print(canPartitionKSubsets(arr, arr.length, 3));
	}

	public static boolean canPartitionKSubsets(int[] nums, int n, int k) {
		int sum = 0;
		for (int i = 0; i < n; i++) {
			sum = sum + nums[i];
		}
		if (sum % k != 0)
			return false;
		return explore(nums, 0, k, sum / k, 0);
	}

	public static boolean explore(int[] nums, int start, int k, int sum, int rem) {

		if (k == 0)
			return true;
		if (sum == rem)
			return explore(nums, 0, k - 1, sum, 0);
		if (start >= nums.length)
			return false;

		for (int i = start; i < nums.length; i++) {
			int ele = 0;
			if (nums[i] != -1 && rem + nums[i] <= sum) {
				ele = nums[i];
				nums[i] = -1;
				if (explore(nums, i + 1, k, sum, rem + ele))
					return true;

				nums[i] = ele;
				return false;
			}

		}

		return explore(nums, start + 1, k, sum, rem);

	}

}

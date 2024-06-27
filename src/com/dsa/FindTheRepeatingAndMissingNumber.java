package com.dsa;

public class FindTheRepeatingAndMissingNumber {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 4, 5 };
		findRepeatingAndMissingNumbers(arr);
	}

	public static int[] findRepeatingAndMissingNumbers(int[] nums) {
		int n = nums.length;
		int duplicate = 0;
		int missing = 0;
		int sum = 0;
		int nsum = (n * (n + 1)) / 2;

		for (int i = 0; i < nums.length; i++) {
			if (i < nums.length - 1 && nums[i] == nums[i + 1])
				duplicate = nums[i];
			else
				sum = sum + nums[i];
		}

		missing = nsum - sum;

		return new int[] { duplicate, missing };

	}

}

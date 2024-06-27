package com.dsa.leetcode75;

public class MaximumAverageSubarrayI {

	public static void main(String[] args) {
		int[] nums = { -1 };
		int k = 1;
		System.out.print(findMaxAverage(nums, k));
	}

	public static double findMaxAverage(int[] nums, int k) {
		double max = -1111;
		int i= 0;
        int j= 0;
        double sum = 0;
        int n = nums.length;
		
        while(j <= n-1){
            sum = sum + nums[j];
            if(j-i+1 == k){
                max =Math.max(max, (sum/k));
                sum = sum - nums[i++];
            }
            j++;
        }
		return max;
	}

}

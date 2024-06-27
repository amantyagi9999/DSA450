package com.dsa;

public class SubarraysWithZeroSum {

	public static void main(String[] args) {
		int[] arr = { 1, 4, -5 };
		System.out.print(countSubarrays(arr.length, arr));

	}

	public static int countSubarrays(int n, int[] arr) {
		int ans = 0;

		for (int i = 0; i < n; i++) {
			int sum = 0;
			for (int j = i; j < n; j++) {
				sum = sum + arr[j];
				if (sum == 0)
					ans++;
			}
		}
		return ans;

	}

}

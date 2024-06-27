package com.dsa;

import java.util.*;

public class MinimumSwapsToSort {

	public static void main(String[] args) {
		int[] arr = { 2, 8, 5, 4 };
		System.out.print(minSwaps(arr));

	}

	public static int minSwaps(int nums[]) {
		int n = nums.length;
		int ans = 0;
		int[] copy = Arrays.copyOfRange(nums, 0, n);
		Arrays.sort(copy);
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();

		for (int i = 0; i < n; i++) {
			map.put(nums[i], i);
		}

		for (int i = 0; i < n; i++) {
			if (nums[i] != copy[i]) {
				ans++;
				int ele = nums[i];
				swap(nums, i, map.get(copy[i]));

				map.put(ele, map.get(copy[i]));
				map.put(copy[i], i);
			}
		}
		return ans;

	}

	public static void swap(int[] arr, int i, int j) {
		int t = arr[i];
		arr[i] = arr[j];
		arr[j] = t;
	}

}

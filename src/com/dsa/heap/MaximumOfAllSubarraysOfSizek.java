package com.dsa.heap;

import java.util.*;

public class MaximumOfAllSubarraysOfSizek {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(List.of(11, 3, 9, 6));
		System.out.print(maxOfSubarray(list, list.size(), 3));
	}

	public static ArrayList<Integer> maxOfSubarray(ArrayList<Integer> nums, int n, int k) {
		ArrayList<Integer> arr = new ArrayList<>();
		int i = 0;
		int j = 0;
		int max = Integer.MIN_VALUE;

		while (j < n) {
			max = Math.max(max, nums.get(j));
			if (j > n)
				break;
			if (j - i + 1 < k) {
				j++;
			} else if (j - i + 1 == k) {
				arr.add(max);
				max = Integer.MIN_VALUE;
				i++;
				j = i;

			}
		}
		return arr;

	}

}

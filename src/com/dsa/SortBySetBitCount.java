package com.dsa;

import java.util.*;

public class SortBySetBitCount {

	public static void main(String[] args) {
		int arr[] = { 5, 2, 3, 9, 4, 6, 7, 15, 32 };
		System.out.print(sortBySetBitCount(arr, arr.length));

	}

	static ArrayList<Integer> sortBySetBitCount(int arr[], int n) {
		ArrayList<ArrayList<Integer>> bitsCount = new ArrayList<>();
		for (int i = 0; i < 33; i++) {
			bitsCount.add(new ArrayList<>());
		}

		for (int i = 0; i < n; i++) {
			int val = countSetBits(arr[i]);
			bitsCount.get(val).add(arr[i]);
		}

		ArrayList<Integer> ans = new ArrayList<>();
		for (int i = 32; i >= 0; i--) {
			for (int j = 0; j < bitsCount.get(i).size(); j++) {
				ans.add(bitsCount.get(i).get(j));
			}
		}

		return ans;

	}

	public static int countSetBits(int num) {
		int c = 0;
		while (num != 0) {
			c = c + (num & 1);
			num = num >> 1;
		}
		return c;
	}

}

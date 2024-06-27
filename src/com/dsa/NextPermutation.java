package com.dsa;

import java.util.*;

public class NextPermutation {

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 6, 5, 4 };
		System.out.print(nextPermutation(arr, arr.length));
	}

	public static List<Integer> nextPermutation(int[] arr, int n) {
		List<Integer> ans = new ArrayList<>();
		int bp = -1;

		for (int i = n - 2; i >= 0; i--) {
			if (arr[i] < arr[i + 1])
				bp = -1;
			break;
		}

		return null;

	}

}

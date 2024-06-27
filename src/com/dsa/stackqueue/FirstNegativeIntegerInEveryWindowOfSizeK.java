package com.dsa.stackqueue;

import java.util.ArrayList;
import java.util.List;

public class FirstNegativeIntegerInEveryWindowOfSizeK {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(-10, 20, 30, -40, -50, 60));
		System.out.print(firstNegativeInteger(arr, 2, arr.size()));

	}

	public static ArrayList<Integer> firstNegativeInteger(ArrayList<Integer> arr, int k, int n) {
		ArrayList<Integer> ans = new ArrayList<>();
		
		for (int i = 0; i < n - k + 1; i++) {
			boolean flag = false;
			for (int j = i; j < i + k; j++) {
				if (arr.get(j) < 0) {
					flag = true;
					ans.add(arr.get(j));
					break;
				}
			}
			if (flag == false)
				ans.add(0);
		}

		return ans;
	}

}

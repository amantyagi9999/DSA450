package com.dsa.backtrack;

import java.util.*;

public class FindMaximumNumberpossiblebydoingAtmostKSwaps {
	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(0, 4, 1, 2, 3));
		System.out.print(maxNumberKSwaps(arr, 2));
	}

	public static boolean compare(ArrayList<Integer> num, ArrayList<Integer> ans) {
		for (int i = 0; i < num.size(); i++) {
			if (num.get(i) > ans.get(i))
				return true;
			if (num.get(i) < ans.get(i))
				return false;
			if (num.get(i) > ans.get(i))
				continue;
		}
		return true;
	}

	public static void explore(int start, int n, int k, ArrayList<Integer> num, ArrayList<Integer> ans) {
		if (k == 0 || start == num.size())
			return;

		int max = num.get(start);
		for (int j = start + 1; j < num.size(); j++) {
			max = Math.max(max, num.get(j));
		}

		for (int i = 1; i < n; i++) {
			if (num.get(start) < num.get(i) && num.get(i) == max) {
				int element = num.get(i);
				num.set(i, num.get(start));
				num.set(start, element);

				if (compare(num, ans) == true) {
					for (int j = 0; j < num.size(); j++) {
						ans.set(j, num.get(j));
					}
				}
				explore(start + 1, n, k - 1, num, ans);

				element = num.get(i);
				num.set(i, num.get(start));
				num.set(start, element);
			}
		}

		explore(start + 1, n, k, num, ans);
	}

	public static ArrayList<Integer> maxNumberKSwaps(ArrayList<Integer> num, int k) {
		int n = num.size();
		ArrayList<Integer> ans = new ArrayList<>(num);
		explore(0, n, k, num, ans);
		return ans;
	}

}

package com.dsa;

import java.util.*;
import java.util.List;

public class CountCustomersWhoDidNotGetAComputer {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>(List.of(4, 2, 1, 1, 3, 2, 3, 4));
		System.out.print(countCustomers2(list, 2));
	}

	public static int countCustomers(ArrayList<Integer> arr, int k) {
		Map<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < arr.size(); i++) {
			map.put(arr.get(i), map.getOrDefault(arr.get(i), 0) + 1);
		}
		boolean assign = false;
		int cust = 0;
		for (int i = 0; i < arr.size(); i++) {
			if (map.get(arr.get(i)) == 2) {
				map.put(arr.get(i), map.get(arr.get(i)) - 1);
				if (k != 0) {
					assign = true;
					k--;
				} else if (k == 0)
					cust++;
			}

			else if (map.get(arr.get(i)) == 1) {
				k++;
			}
		}

		return cust;
	}

	public static int countCustomers2(ArrayList<Integer> arr, int k) {
		int[] p = new int[arr.size()];
		Arrays.fill(p, 0);
		int occupied = 0, ans = 0;
		
		for (int i = 0; i < arr.size(); i++) {
			if (p[arr.get(i)] == 0) {
				p[arr.get(i)] = 1;
				if (occupied < k) {
					occupied++;
					p[arr.get(i)] = 2;
				} else
					ans++;
			} else {
				if (p[arr.get(i)] == 2)
					occupied--;
				p[arr.get(i)] = 0;
			}
		}
		return ans;

	}

}

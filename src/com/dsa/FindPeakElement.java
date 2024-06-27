package com.dsa;

import java.util.ArrayList;
import java.util.List;

public class FindPeakElement {

	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 5, 4, 3, 2, 1));
		System.out.print(findPeakElement(list));

	}

	public static int findPeakElement(List<Integer> a) {
		int n = a.size();
		int ans = a.get(0);

		for (int i = 0; i < n - 1; i++) {
			if (a.get(i) > a.get(i + 1)) {
				ans = a.get(i);
				break;

			}

		}
		return ans;
	}

}

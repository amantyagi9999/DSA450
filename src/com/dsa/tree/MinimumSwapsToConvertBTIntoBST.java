package com.dsa.tree;

import java.util.*;

public class MinimumSwapsToConvertBTIntoBST {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7));
		System.out.print(minimumSwaps(arr, arr.size()));
	}

	public static int minimumSwaps(ArrayList<Integer> arr, int n) {
		ArrayList<Integer> in = new ArrayList<>();
		inorder(0, arr, n, in);
		ArrayList<Pair> list = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			list.add(new Pair(in.get(i), i));
		}

		list.sort(new Comparator<Pair>() {
			@Override
			public int compare(Pair o1, Pair o2) {
				return o1.first - o2.first;
			}
		});

		Boolean[] vis = new Boolean[n];
		Arrays.fill(vis, false);
		int ans = 0;
		for (int i = 0; i < n; i++) {
			if (vis[i] || list.get(i).second == i)
				continue;

			int cyclesize = 0;
			int j = i;
			while (!vis[j]) {
				vis[j] = true;
				j = list.get(j).second;
				cyclesize++;
			}

			if (cyclesize > 0) {
				ans += (cyclesize - 1);
			}
		}

		return ans;

	}

	public static void inorder(int i, ArrayList<Integer> arr, int n, ArrayList<Integer> in) {
		if (i >= n)
			return;

		inorder(2 * i + 1, arr, n, in);
		in.add(arr.get(i));
		inorder(2 * i + 2, arr, n, in);
	}

}

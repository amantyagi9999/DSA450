package com.dsa.greedy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BoardCutting {

	public static void main(String[] args) {
		ArrayList<Integer> horizontal = new ArrayList<>(List.of(5));
		ArrayList<Integer> vertical = new ArrayList<>(List.of(2));

		System.out.print(boardCutting(horizontal, vertical, 2, 2));

	}

	public static int boardCutting(ArrayList<Integer> horizontal, ArrayList<Integer> vertical, int m, int n) {
		Collections.sort(horizontal, Collections.reverseOrder());
		Collections.sort(vertical, Collections.reverseOrder());
		int h = 1;
		int v = 1;
		int cost = 0;
		int i = 0;
		int j = 0;
		m = m - 1;
		n = n - 1;
		while (i < m && j < n) {
			if (horizontal.get(i) > vertical.get(j)) {
				cost = cost + horizontal.get(i) * v;
				h++;
				i++;
			} else {
				cost = cost + vertical.get(j) * h;
				v++;
				j++;
			}
		}

		// int total = 0;
		while (i < m) {
			cost = cost + horizontal.get(i) * v;
			h++;
			i++;
		}
		while (j < n) {
			cost = cost + vertical.get(j) * h;
			v++;
			j++;
		}

		return cost;

	}

}

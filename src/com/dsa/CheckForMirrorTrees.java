package com.dsa;

import java.util.ArrayList;
import java.util.Collections;

public class CheckForMirrorTrees {

	public static void main(String[] args) {
		int[][] edgeA = { { 0, 1 }, { 1, 2 }, { 1, 3 }, { 1, 4 } };
		int[][] edgeB = { { 0, 1 }, { 1, 4 }, { 1, 3 }, { 1, 2 } };
		System.out.print(checkMirror(5, edgeA, edgeB));
	}

	public static boolean checkMirror(int n, int[][] edgesA, int[][] edgesB) {
		ArrayList<ArrayList<Integer>> listA = new ArrayList<>(n);
		ArrayList<ArrayList<Integer>> listB = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			listA.add(new ArrayList<>());
			listB.add(new ArrayList<>());
		}

		for (int i = 0; i < edgesA.length; i++) {
			listA.get(edgesA[i][0]).add(edgesA[i][1]);
			listB.get(edgesB[i][0]).add(edgesB[i][1]);
		}

		if (listA.size() != listB.size())
			return false;
		else {
			for (int i = 0; i < listA.size(); i++) {
				if (listB.get(i).size() > 1) {
					ArrayList<Integer> temp = listB.get(i);
					Collections.reverse(temp);
					if (!temp.equals(listA.get(i)))
						return false;

				}

			}

		}

		return true;
	}

}

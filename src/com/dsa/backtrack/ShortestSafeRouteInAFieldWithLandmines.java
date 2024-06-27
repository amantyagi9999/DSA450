package com.dsa.backtrack;

import java.util.ArrayList;
import java.util.List;

public class ShortestSafeRouteInAFieldWithLandmines {

	public static void main(String[] args) {
		ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
		ArrayList<Integer> l1 = new ArrayList<>(List.of(1, 1, 1, 1));
		arr.add(l1);
		ArrayList<Integer> l2 = new ArrayList<>(List.of(1, 1, 1, 1));
		arr.add(l2);
		ArrayList<Integer> l3 = new ArrayList<>(List.of(1, 1, 0, 1));
		arr.add(l3);
		ArrayList<Integer> l4 = new ArrayList<>(List.of(0, 1, 1, 1));
		arr.add(l4);
		System.out.print(shortestPath(arr));
	}

	public static int shortestPath(ArrayList<ArrayList<Integer>> field) {
		int n = field.size();
		int m = field.get(0).size();
		return explore(0, 0, n, m, field);
	}

	public static int explore(int r, int c, int n, int m, ArrayList<ArrayList<Integer>> field) {
		
		
		
		for(int i = 0; i< n; i++) {
			if(isSafe(field, i, c)) {
				field.get(i).set(c, )
			}
		}

	}

}

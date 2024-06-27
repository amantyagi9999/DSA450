package com.dsa.stackqueue;

import java.util.*;

public class ValidStackPermutation {

	public static void main(String[] args) {
		ArrayList<Integer> first = new ArrayList<>(List.of(2, 4, 6));
		ArrayList<Integer> second = new ArrayList<>(List.of(4, 6, 2));

		System.out.print(validStackPermutation(first, second));
	}

	public static boolean validStackPermutation(ArrayList<Integer> first, ArrayList<Integer> other) {
		Stack<Integer> s = new Stack<Integer>();
		int j = 0;
		for (int i = 0; i < first.size(); i++) {
			s.push(first.get(i));
			while (!s.isEmpty() && s.peek() == other.get(j)) {
				s.pop();
				j++;
			}
		}

		return s.isEmpty() ? true : false;

	}

}

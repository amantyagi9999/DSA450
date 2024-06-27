package com.dsa.stackqueue;

import java.util.*;

public class GameWithString {

	public static void main(String[] args) {
		System.out.print(minValue("abccc", 1));
	}

	static int minValue(String s, int k) {
		int n = s.length();
		PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
		HashMap<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < n; i++) {
			char ch = s.charAt(i);
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		for (Map.Entry<Character, Integer> m : map.entrySet()) {
			pq.add(m.getValue());
		}

		while (k != 0) {
			pq.add(pq.poll() - 1);
			k--;
		}
		int sum = 0;
		while (!pq.isEmpty()) {
			int x = pq.poll();
			sum = sum + (x * x);
		}
		return sum;

	}

}

package com.dsa;

import java.util.*;

public class SecondMostRepeatedStringSequence {

	public static void main(String[] args) {
		String[] arr = { "aaa", "bbb", "ccc", "bbb", "aaa", "aaa" };
		System.out.print(secFrequent(arr, arr.length));

	}

	static String secFrequent(String arr[], int N) {
		Map<String, Integer> map = new HashMap<String, Integer>();
		for (int i = 0; i < arr.length; i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
		}
		int k = 1;

		PriorityQueue<Map.Entry<String, Integer>> pq = new PriorityQueue<>((o1, o2) -> o2.getValue() - o1.getValue());
		pq.addAll(map.entrySet());

		pq.poll();
		return pq.poll().getKey();

	}

}

package com.dsa;

import java.util.*;

public class RearrangeString {

	public static void main(String[] args) {
		System.out.print(reArrangeString("bbb"));
	}

	public static String reArrangeString(String s) {
		char[] arr = s.toCharArray();
		// PriorityQueue<Pair> pq = new PriorityQueue<Pair>();

		Queue<Pair> pq = new PriorityQueue<>((x, y) -> y.freq - x.freq);

		Map<Character, Integer> map = new HashMap<Character, Integer>();
		for (int i = 0; i < arr.length; i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
		}

		for (Map.Entry<Character, Integer> m : map.entrySet())
			pq.add(new Pair(m.getKey(), m.getValue()));

		StringBuilder sb = new StringBuilder();

		Pair p = pq.poll();
		sb.append(p.ch);
		p.freq--;

		while (!pq.isEmpty()) {
			Pair curr = pq.poll();
			sb.append(curr.ch);
			curr.freq--;

			if (p.freq > 0)
				pq.add(p);
			p = curr;

		}

		return p.freq > 0 ? "not possible" : sb.toString();

	}

}

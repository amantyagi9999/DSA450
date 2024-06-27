package com.dsa.greedy;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class RearrangeCharacters {

	public static void main(String[] args) {
		System.out.print(rearrangeCharacters("geeksforgeeks"));
	}

	public static String rearrangeCharacters(String s) {
		int n = s.length();
		char[] arr = s.toCharArray();
		PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> b.freq - a.freq);
		Map<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < n; i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
		}

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
			pq.add(new Pair(entry.getKey(), entry.getValue()));
		}

		StringBuilder ans = new StringBuilder();
		Pair p = pq.poll();
		ans.append(p.ch);
		p.freq--;

		while (!pq.isEmpty()) {
			Pair curr = pq.poll();
			ans.append(curr.ch);
			curr.freq--;
			if (p.freq > 0)
				pq.add(p);

			p = curr;

		}

		return p.freq > 0 ? "-1" : ans.toString();

	}

}

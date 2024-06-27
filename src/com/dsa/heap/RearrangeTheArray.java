package com.dsa.heap;

import java.util.*;

public class RearrangeTheArray {

	public static void main(String[] args) {
		ArrayList<Integer> arr = new ArrayList<>(List.of(21, 12, 21, 12, 12, 21));
		System.out.print(rearrange(arr));
	}

	public static ArrayList<Integer> rearrange(ArrayList<Integer> arr) {
		int n = arr.size();
		Map<Integer, Integer> map = new HashMap<>();
		for (int i = 0; i < n; i++) {
			map.put(arr.get(i), map.getOrDefault(arr.get(i), 0) + 1);
		}

		PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> b.freq - a.freq);
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			pq.add(new Pair(entry.getKey(), entry.getValue()));
		}

		ArrayList<Integer> ans = new ArrayList<>();

		Pair p = pq.poll();
		ans.add(p.num);
		p.freq--;

		while (!pq.isEmpty()) {
			Pair curr = pq.poll();
			ans.add(curr.num);
			curr.freq--;

			if (p.freq > 0) {
				pq.add(p);
			}
			p = curr;

		}

		return p.freq > 0 ? new ArrayList<>() : ans;

	}

}

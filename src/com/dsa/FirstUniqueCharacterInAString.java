package com.dsa;

import java.util.*;

public class FirstUniqueCharacterInAString {

	public static void main(String[] args) {
		System.out.print(firstNonRepeating("bab"));
	}

	public static ArrayList<Character> firstNonRepeating(String stream) {
		int[] freq = new int[26];
		Queue<Character> q = new LinkedList<>();
		ArrayList<Character> res = new ArrayList<>();
		int n = stream.length();

		for (int i = 0; i < n; i++) {
			char ch = stream.charAt(i);
			freq[ch - 'a']++;
			if (freq[ch - 'a'] == 1) {
				q.add(ch);
			}

			while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
				q.poll();
			}
			if (!q.isEmpty())
				res.add(q.peek());

		}
		return res;

	}

}

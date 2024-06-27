package com.dsa;

import java.util.*;

public class ShortestSubstringWithAllCharacters {

	public static void main(String[] args) {
		System.out.print(shortestSubstring("abbbcbbbbabbc"));
	}

	public static String shortestSubstring(String s) {
		int n = s.length();
		Map<Character, Integer> map = new HashMap<>();
		int distcount = 0;
		boolean[] visit = new boolean[26];
		for (int i = 0; i < n; i++) {
			char ch = s.charAt(i);
			if (visit[ch - 'a'] == false) {
				distcount++;
				visit[ch - 'a'] = true;
			}
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		int start = 0;
		int startIndex = -1;
		int min = Integer.MAX_VALUE;
		int count = 0;
		int[] countchar = new int[26];

		for (int i = 0; i < n; i++) {
			char ch = s.charAt(i);
			countchar[ch - 'a']++;

			if (countchar[ch - 'a'] == 1)
				count++;

			if (count == distcount) {
				while (countchar[s.charAt(start) - 'a'] > 1) {
					if (countchar[s.charAt(start) - 'a'] > 1)
						countchar[s.charAt(start) - 'a']--;

					start++;
				}

				int size = i - start + 1;
				if (size < min) {
					min = size;
					startIndex = start;
				}
			}

		}
		return s.substring(startIndex, startIndex + min);
	}

}

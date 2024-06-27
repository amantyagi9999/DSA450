package com.dsa;

import java.util.*;

public class MinimumNumberOfSwapsForBracketBalancing {

	public static void main(String[] args) {
		String str = "())()(";
		System.out.print(miniNumOfSwaps(str, str.length()));

	}

	public static int miniNumOfSwaps(String str, int n) {
		List<Integer> pos = new ArrayList<>();
		for (int i = 0; i < n; i++) {
			if (str.charAt(i) == '(')
				pos.add(i);
		}

		int p = 0;
		int count = 0;
		int swap = 0;
		char[] charr = str.toCharArray();

		for (int i = 0; i < n; i++) {
			if (charr[i] == '(') {
				count++;
				p++;
			} else
				count--;

			if (count < 0) {
				swap = swap + pos.get(p) - i;
				char t = charr[i];
				charr[i] = charr[pos.get(p)];
				charr[pos.get(p)] = t;
				p++;
				count = 1;
			}
		}

		return swap;
	}

}

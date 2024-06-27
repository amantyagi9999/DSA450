package com.dsa;

public class LongestPrefixSuffix {

	public static void main(String[] args) {
		System.out.print(lps("acccbaaacccbaac"));
	}

	static int lps(String s) {
		int n = s.length();
		int[] lps = new int[n];
		lps[0] = 0;

		int i = 0;
		int lpsindex = 1;
		while (lpsindex < n) {
			if (s.charAt(i) == s.charAt(lpsindex)) {
				i++;
				lps[lpsindex] = i;
				lpsindex++;
			} else {
				if (i != 0)
					i = lps[i - 1];

				else {
					lps[lpsindex] = 0;
					lpsindex++;
				}

			}
		}

		return lps[n - 1];

	}

}

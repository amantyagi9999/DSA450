package com.dsa;

public class MergeStringsAlternately {

	public static void main(String[] args) {
		System.out.print(mergeAlternately("abcd", "pq"));

	}

	public static String mergeAlternately(String word1, String word2) {
		StringBuilder sb = new StringBuilder();
		int n = word1.length();
		int m = word2.length();
		int i = 0;
		int j = 0;
		while (i < n && j < m) {
			sb.append(word1.charAt(i));
			sb.append(word2.charAt(j));
			i++;
			j++;
		}

		if (i == n) {
			sb.append(word2.substring(j, m));
		} else {
			sb.append(word1.substring(i, n));
		}

		return sb.toString();

	}

}

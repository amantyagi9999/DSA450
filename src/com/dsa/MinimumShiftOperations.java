package com.dsa;

public class MinimumShiftOperations {

	public static void main(String[] args) {
		System.out.print(minShift("ABCD", "BACD"));
	}

	public static int minShift(String s1, String s2) {
		int n = s1.length();
		if (n != s2.length())
			return -1;
		int[] arr = new int[26];

		for (int i = 0; i < n; i++) {
			arr[s1.charAt(i) - 'A']++;
			arr[s2.charAt(i) - 'A']--;
		}

		for (int i = 0; i < 26; i++) {
			if (arr[i] != 0)
				return -1;
		}

		int ans = 0;

		int i = n - 1;
		int j = n - 1;

		while (i >= 0 && j >= 0) {
			while (i >= 0 && s1.charAt(i) != s2.charAt(j)) {
				ans++;
				i--;
			}
			i--;
			j--;
		}
		return ans;
	}

}

package com.dsa.leetcode75;

public class MaximumNumberofVowelsSubstringofGivenLength {

	public static void main(String[] args) {
		System.out.print(maxVowels2("abciiidef", 3));
	}

	public static int maxVowels2(String s, int k) {
		int n = s.length();
		int maxVowels = 0;
		int count = 0;

		int[] vowels = new int[128];
		vowels['a'] = 1;
		vowels['e'] = 1;
		vowels['i'] = 1;
		vowels['o'] = 1;
		vowels['u'] = 1;

		for (int i = 0; i < k; i++) {
			count += vowels[s.charAt(i)];
		}

		maxVowels = count;
		for (int i = k; i < n; i++) {
			count += vowels[s.charAt(i)] - vowels[s.charAt(i - k)];
			maxVowels = Math.max(maxVowels, count);
			// System.out.println(Arrays.toString(vowels));
			if (maxVowels == k) {
				return maxVowels;
			}
		}
		return maxVowels;
	}

	public static int maxVowels(String s, int k) {
		int N = s.length(), maxi = 0, curr = 0, j = 0;
		for (int i = 0; i < k; i++) {
			if (isvowel(s.charAt(i)))
				curr++;
		}
		maxi = Math.max(maxi, curr);

		for (int i = k; i < N; i++) {
			if (isvowel(s.charAt(j)))
				curr--;
			j++;

			if (isvowel(s.charAt(i)))
				curr++;

			maxi = Math.max(maxi, curr);
		}

		return maxi;

	}

	public static boolean isvowel(char c) {
		return (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u');
	}

}

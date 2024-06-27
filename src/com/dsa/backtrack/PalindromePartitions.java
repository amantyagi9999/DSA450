package com.dsa.backtrack;

import java.util.ArrayList;

public class PalindromePartitions {

	public static void main(String[] args) {
		System.out.print(partition("aaab"));

	}

	public static ArrayList<ArrayList<String>> partition(String s) {
		ArrayList<ArrayList<String>> ans = new ArrayList<>();
		explore(0, s, new ArrayList<String>(), ans);
		return ans;
	}

	public static void explore(int i, String s, ArrayList<String> list, ArrayList<ArrayList<String>> ans) {
		if (i == s.length()) {
			ans.add(new ArrayList<>(list));
			return;
		}

		for (int j = i; j < s.length(); j++) {
			String t = "" + s.substring(i, j + 1);
			if (palindrome(t)) {
				list.add(t);
				explore(j + 1, s, list, ans);
				list.remove(list.size() - 1);
			}
		}

	}

	public static boolean palindrome(String str) {
		int s = 0;
		int e = str.length() - 1;
		while (s <= e) {
			if (str.charAt(s) != str.charAt(e)) {
				return false;
			}
			s++;
			e--;

		}
		return true;
	}

}

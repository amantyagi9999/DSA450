package com.dsa;

import java.util.*;

public class WordBreak {

	public static void main(String[] args) {
		String s = "ilike";
		ArrayList<String> dict = new ArrayList<>(List.of("i", "like", "sam", "sung", "samsung", "mobile"));
		// String[] dictionary = { "i", "like", "sam", "sung", "samsung", "mobile" };
		System.out.print(wordBreak(dict.size(), s, dict));
	}

	public static int wordBreak(int n, String s, ArrayList<String> dictionary) {
		ArrayList<String> ans = new ArrayList<>();
		StringBuilder sb = new StringBuilder(s);
		solve(0, sb, dictionary, ans);
		System.out.println("Formed Sentence.." + ans);
		return 1;
	}

	public static void solve(int i, StringBuilder sb, ArrayList<String> dictionary, ArrayList<String> ans) {
		if (i == sb.length()) {
			ans.add(sb.toString());
			return;
		}

		for (int j = i + 1; j <= sb.length(); j++) {
			String sub = "" + sb.substring(i, j);
			if (isPresent(sub, dictionary)) {
				sb.insert(j, ' ');
				solve(j + 1, sb, dictionary, ans);
				sb.deleteCharAt(j);
			}
		}
	}

	public static boolean isPresent(String str, ArrayList<String> dict) {
		for (int i = 0; i < dict.size(); i++) {
			if (dict.get(i).equals(str))
				return true;
		}
		return false;

	}

}

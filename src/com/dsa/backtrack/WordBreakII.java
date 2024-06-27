package com.dsa.backtrack;

import java.util.ArrayList;
import java.util.List;

public class WordBreakII {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<>(List.of("god", "is", "now", "no", "where", "here"));
		String s = "godisnowherenowhere";

		System.out.print(wordBreak(s, list));

	}

	public static ArrayList<String> wordBreak(String s, ArrayList<String> list) {
		ArrayList<String> ans = new ArrayList<>();
		StringBuilder sb = new StringBuilder(s);
		explore(0, sb, list, ans);
		return ans;
	}

	public static void explore(int i, StringBuilder sb, ArrayList<String> list, ArrayList<String> ans) {
		if (i == sb.length()) {
			ans.add(sb.toString().substring(0, sb.length()-1));
			return;
		}

		for (int j = i ; j <= sb.length(); j++) {
			String s =sb.substring(i, j);
			//System.out.print(s);

			if (list.contains(s)) {
				sb.insert(j, ' ');
				explore(j + 1, sb, list, ans);
				sb.deleteCharAt(j);
			}

		}
	}

}

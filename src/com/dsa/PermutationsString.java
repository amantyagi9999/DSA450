package com.dsa;

import java.util.ArrayList;
import java.util.List;

public class PermutationsString {

	public static void main(String[] args) {
		System.out.print(findPermutations("cba"));

	}

	public static void solve(String arr, StringBuilder sb, List<String> ans, boolean[] freq) {
		if (arr.length() == sb.length()) {
			ans.add(sb.toString());
		}

		for (int i = 0; i < arr.length() ; i++) {
			char ch = arr.charAt(i);
			if (!freq[i]) {
				sb.append(ch);
				freq[i] = true;
				solve(arr, sb, ans, freq);
				sb.deleteCharAt(sb.length()-1);
				freq[i] = false;
			}
		}
	}

	public static List<String> findPermutations(String s) {
		//char[] strarr = s.toCharArray();
		List<String> ans = new ArrayList<>();
		boolean[] freq = new boolean[s.length()];
		solve(s, new StringBuilder(), ans, freq);
		return ans;
	}

}

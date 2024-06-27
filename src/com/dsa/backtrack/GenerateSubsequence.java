package com.dsa.backtrack;

import java.util.*;

public class GenerateSubsequence {

	public static void main(String[] args) {
		System.out.print(subSequence("abc"));

	}

	public static List<String> subSequence(String str) {
		List<String> ans = new ArrayList<>();

		for (int i = 0; i < str.length(); i++) {
			for (int j = i; j < str.length(); j++) {
				String t = str.substring(0, i) + str.substring(i + 1, j);
				ans.add(t);

			}

		}
		return ans;

	}

}

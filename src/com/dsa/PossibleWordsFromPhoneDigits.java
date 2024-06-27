package com.dsa;

import java.util.*;

public class PossibleWordsFromPhoneDigits {

	public static void main(String[] args) {
		int[] arr = { 2, 3, 4 };
		System.out.print(possibleWords(arr, arr.length));
	}

	static ArrayList<String> possibleWords(int[] a, int N) {
		HashMap<Integer, String> mp = new HashMap<>();
		mp.put(1, "");
		mp.put(2, "abc");
		mp.put(3, "def");
		mp.put(4, "ghi");
		mp.put(5, "jkl");
		mp.put(6, "mno");
		mp.put(7, "pqrs");
		mp.put(8, "tuv");
		mp.put(9, "wxyz");

		ArrayList<String> ans = new ArrayList<>();
		solve(a, N, mp, ans, "", 0);
		return ans;
	}

	static void solve(int[] a, int N, HashMap<Integer, String> mp, ArrayList<String> ans, String temp, int ind) {
		if (temp.length() == N) {
			ans.add(temp);
			return;
		}
		for (int i = 0; i < mp.get(a[ind]).length(); i++) {
			String temp1 = temp + mp.get(a[ind]).charAt(i);
			solve(a, N, mp, ans, temp1, ind + 1);
		}
	}

}

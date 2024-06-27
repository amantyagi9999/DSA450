package com.dsa;

public class ConvertSentence {

	public static void main(String[] args) {
		System.out.print(convertSentence("JVWN"));
	}

	public static String convertSentence(String s) {
		String freq[] = { "2", "22", "222", "3", "33", "333", "4", "44", "444", "5", "55", "555", "6", "66", "666", "7",
				"77", "777", "7777", "8", "88", "888", "9", "99", "999", "9999" };

		StringBuilder ans = new StringBuilder();
		for (int i = 0; i < s.length(); i++) {
			// Finding the position of the character in the freq array.

			int pos = (s.charAt(i) - 'A');
			ans.append(freq[pos]);
		}

		return ans.toString();

	}

}

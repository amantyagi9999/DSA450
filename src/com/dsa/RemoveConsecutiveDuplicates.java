package com.dsa;

public class RemoveConsecutiveDuplicates {

	public static void main(String[] args) {
		System.out.print(removeConsecutiveDuplicates("aazbbby"));
	}

	public static String removeConsecutiveDuplicates(String s) {
		int n = s.length();
		StringBuilder sb = new StringBuilder(s);
		int i = 0;
		while (i < sb.length()-1) {
			if (sb.charAt(i) == sb.charAt(i + 1)) {
				sb.deleteCharAt(i + 1);
			} else
				i++;

		}

		return sb.toString();
	}

}

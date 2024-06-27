package com.dsa.greedy;

public class EncodeTheMessage {

	public static void main(String[] args) {
		System.out.print(encode("vvaabaavvv"));
	}

	public static String encode(String message) {
		int count = 1;
		char ch = message.charAt(0);
		StringBuilder str = new StringBuilder();

		for (int i = 1; i < message.length(); i++) {
			char ch1 = message.charAt(i);
			if (ch == ch1) {
				count++;
			} else {
				str.append(ch);
				str.append(count);
				count = 1;
			}
			ch = ch1;
		}
		if (count >= 1) {
			str.append(message.charAt(message.length() - 1));
			str.append(count);
		}
		return str.toString();
	}

}

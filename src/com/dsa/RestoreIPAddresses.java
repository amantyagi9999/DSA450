package com.dsa;

import java.util.*;

public class RestoreIPAddresses {

	public static void main(String[] args) {
		System.out.print(generateIPAddress("02300"));

	}

	public static void solve(int i, int n, String s, int part, String ip, List<String> ans) {
		if (i == n || part == 4) {
			if (i == n && part == 4)
				ans.add(ip.substring(0, ip.length() - 1));
		}

		if (i + 1 <= s.length() && isValid(s.substring(i, i + 1)))
			solve(i + 1, n, s, part + 1, ip + s.substring(i, i + 1) + ".", ans);

		if (i + 2 <= s.length() && isValid(s.substring(i, i + 2)))
			solve(i + 2, n, s, part + 1, ip + s.substring(i, i + 2) + ".", ans);

		if (i + 3 <= s.length() && isValid(s.substring(i, i + 3)))
			solve(i + 3, n, s, part + 1, ip + s.substring(i, i + 3) + ".", ans);

	}

	public static boolean isValid(String ip) {

		if (ip.length() == 1)
			return true;

		else if (ip.length() > 1) {
			if (ip.charAt(0) == '0')
				return false;
			else if (Integer.valueOf(ip) > 255)
				return false;
		}

		return true;
	}

	public static List<String> generateIPAddress(String s) {
		int n = s.length();
		List<String> ans = new ArrayList<>();
		solve(0, n, s, 0, "", ans);
		return ans;
	}

}

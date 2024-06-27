package com.dsa;

import java.util.ArrayList;
import java.util.*;

public class GroupAnagrams {

	public static void main(String[] args) {
		ArrayList<String> input = new ArrayList<String>(List.of("abc", "ged", "dge", "bac"));
		System.out.print(groupAnagramsTogether(input));

	}

	public static ArrayList<ArrayList<String>> groupAnagramsTogether(ArrayList<String> strList) {
		ArrayList<ArrayList<String>> ans = new ArrayList<>();
		Map<String, ArrayList<String>> map = new HashMap<>();

		for (String str : strList) {
			char[] arr = str.toCharArray();
			Arrays.sort(arr);
			String temp = new String(arr);

			if (map.containsKey(temp)) {
				ArrayList<String> list = map.get(temp);
				list.add(str);
				map.put(temp, list);
			} else {
				ArrayList<String> templist = new ArrayList<>();
				templist.add(str);
				map.put(temp, templist);
			}

		}

		for (Map.Entry<String, ArrayList<String>> entry : map.entrySet()) {
			ans.add(entry.getValue());

		}

		return ans;

	}

}

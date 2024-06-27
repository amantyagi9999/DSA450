package com.dsa.leetcode75;

import java.util.*;

public class AsteroidCollision {

	public static void main(String[] args) {
		int[] asteroids = { 8, -8 };
		System.out.print(asteroidCollision(asteroids));
	}

	public static int[] asteroidCollision(int[] arr) {
		Stack<Integer> st = new Stack<>();
		int n = arr.length;
		for (int i = 0; i < n; i++) {
			int a = arr[i];

			while (!st.isEmpty() && a < 0 && st.peek() > 0) {
				int sum = a + st.peek();
				if (sum < 0) {
					st.pop();
				} else if (sum > 0)
					a = 0;
				else {
					a = 0;
					st.pop();
				}
			}
			if (a != 0)
				st.push(a);
		}

		int[] ans = new int[st.size()];

		for (int i = ans.length - 1; i >= 0; i--) {
			ans[i] = st.pop();

		}

		return ans;

	}

}

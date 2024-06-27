package com.dsa.backtrack;

import java.util.*;

public class KthPermutationSequenceOfFirstNNaturalNumbers {

	public static void main(String[] args) {
		// System.out.print(kthPermutation(15, 3));
		System.out.print(kthPermutation2(15, 3));

	}

	public static ArrayList<Integer> kthPermutation(int n, int k) {
		ArrayList<Integer> ans = new ArrayList<>();
		int fact = 1;
		ArrayList<Integer> numbers = new ArrayList<>();
		for (int i = 1; i < n; i++) {
			fact = fact * i;
			numbers.add(i);
		}
		numbers.add(n);
		k = k - 1;

		while (true) {
			ans.add(numbers.get(k / fact));
			numbers.remove(k / fact);

			if (numbers.size() == 0)
				break;
			k = k % fact;
			fact = fact / numbers.size();
		}
		return ans;
	}

	public static String getPermutation(int n, int k) {
		List<Integer> a = new ArrayList<>();
		StringBuilder s = new StringBuilder();
		int f = 1;
		for (int i = 1; i < n; i++) {
			f = f * i;
			a.add(i);
		}
		a.add(n);
		k--;
		while (true) {
			s.append(a.get(k / f));
			a.remove(k / f);
			if (a.size() == 0) {
				break;
			}
			k %= f;
			f /= a.size();
		}
		return s.toString();
	}

	public static ArrayList<Integer> kthPermutation2(int n, int k) {
		ArrayList<Integer> answer = new ArrayList<>();
		ArrayList<Integer> numbersLeft = new ArrayList<>(n);

		for (int i = 0; i < n; i++) {
			numbersLeft.add(i + 1);
		}
		k--;

		for (int i = 0; i < n; i++) {
			int index, position;
			int currentN = n - i;
			int nPartial = 1;

			currentN--;

			// Calculating nPartial such that nPartial > K.
			while (k >= nPartial && currentN > 0) {
				nPartial *= currentN;
				currentN--;
			}

			index = k / nPartial;
			k %= nPartial;

			position = index;

			int number = numbersLeft.get(position);

			// Pushing this number into our answer vector.
			answer.add(number);

			// Erasing this number from numbersLeft vector.
			numbersLeft.remove(position);
			// numbersLeft.erase (numbersLeft.begin() + position );
		}

		return answer;
	}

}

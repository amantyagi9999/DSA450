package com.dsa;

public class SumofMiddleElementsoftwosortedarrays {

	public static void main(String[] args) {

		int Ar1[] = { 1, 2, 4, 6, 10 };
		int Ar2[] = { 4, 5, 6, 9, 12 };

		System.out.print(findMidSum(Ar1, Ar2, Ar1.length));

	}

	static int findMidSum(int[] ar1, int[] ar2, int n) {

		int low = 0;
		int high = n - 1;

		while (low <= high) {
			int mid1 = (low + high) / 2;
			int mid2 = n - mid1;

			int l1 = mid1 > 0 ? ar1[mid1 - 1] : Integer.MIN_VALUE;
			int l2 = mid2 > 0 ? ar2[mid2 - 1] : Integer.MIN_VALUE;

			int r1 = mid1 < n ? ar1[mid1] : Integer.MAX_VALUE;
			int r2 = mid2 < n ? ar2[mid2] : Integer.MAX_VALUE;

			if (l1 <= r2 && l2 <= r1) {
				return Math.max(l1, l2) + Math.min(r1, r2);
			}

			else if (l2 > r1)
				low = mid1 + 1;
			else
				high = mid1 - 1;
		}

		return low;

	}

}

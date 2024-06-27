package com.dsa;

public class SmallestNumberLeastNTrailingZerosInFactorial {

	public static void main(String[] args) {
		System.out.print(findSmallestNumber(2));

	}

	public static int findSmallestNumber(int n) {
		int low = 0;
		int high = n * 5;
		int ans = high;
		
		while (low <= high) {
			int mid = low + (high - low) / 2;
			int count = 0;
			int num = 5;
			while (mid / num != 0) {
				count += mid / num;
				num *= 5;
			}
			if (count < n) {
				low = mid + 1;
			} else {
				ans = Math.min(ans, mid);
				high = mid - 1;
			}
		}
		return ans;
	}

}

package com.dsa.leetcode75;

public class CanPlaceFlowers605 {

	public static void main(String[] args) {
		int[] arr = { 0, 1, 0 };
		System.out.print(canPlaceFlowers(arr, 1));
	}

	public static boolean canPlaceFlowers(int[] flowerbed, int n) {
		int m = flowerbed.length;

		for (int i = 0; i < m; i++) {
			if (flowerbed[i] == 0) {
				boolean checkleft = (i == 0) || (flowerbed[i - 1] == 0);
				boolean checkright = (i == m - 1) || (flowerbed[i + 1] == 0);

				if (checkleft && checkright) {
					flowerbed[i] = 1;
					n--;
				}
			}

		}
		return n == 0 ? true : false;

	}

}

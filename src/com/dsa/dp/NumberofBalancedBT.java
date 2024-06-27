package com.dsa.dp;

public class NumberofBalancedBT {

	public static void main(String[] args) {
		System.out.print(countBalancedBinaryTree(4));
	}

	static int m = 1000000007;

	public static int countBalancedBinaryTree(int n) {
		if (n == 0 || n == 1)
			return 1;

		return countBalancedBinaryTree(n - 1) * (countBalancedBinaryTree(n - 1) + 2 * countBalancedBinaryTree(n - 2));
	}

}

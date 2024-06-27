package com.dsa;

public class ModularExponentiationForLargeNumbers {

	public static void main(String[] args) {
		System.out.print(PowMod(3030034030l, 2434340340l, 4434334l));
	}

	public static long PowMod(long x, long n, long m) {
		long res = 1l;

		while (n > 0) {
			long d = n % 2;
			if (n % 2 == 1) {
				res = (res * x) % m;
			}
			x = (x * x) % m;
			n = n / 2;
		}
		return res;
	}

}

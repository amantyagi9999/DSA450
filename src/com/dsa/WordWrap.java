package com.dsa;

import java.util.Arrays;

public class WordWrap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int wordWrap(String[] words, int currentIndex, int characterCount, int spacesCount, int totalSpaces,
			int[][] cache) {
		if (currentIndex >= words.length) {
			int spacesLeft = totalSpaces - (characterCount + spacesCount);
			return spacesLeft * spacesLeft * spacesLeft;
		}
		int currentWordLength = words[currentIndex].length();
		int remainingSpaces = totalSpaces - (characterCount + spacesCount);

		if (cache[currentIndex][remainingSpaces] != -1) {
			return cache[currentIndex][remainingSpaces];
		}

		int whenIDontTake = remainingSpaces * remainingSpaces * remainingSpaces
				+ wordWrap(words, currentIndex + 1, currentWordLength, 0, totalSpaces, cache);
		int whenITake = Integer.MAX_VALUE;

		if (remainingSpaces > currentWordLength) {
			whenITake = wordWrap(words, currentIndex + 1, characterCount + currentWordLength, spacesCount + 1,
					totalSpaces, cache);
		}

		return cache[currentIndex][remainingSpaces] = Math.min(whenIDontTake, whenITake);
	}

	public static int wordWrap(String[] words, int m, int n) {
		// Write your code here.
		int[][] cache = new int[n + 1][m + 2];
		for (int[] row : cache) {
			Arrays.fill(row, -1);
		}
		return wordWrap(words, 0, 0, -1, m, cache);
	}

}

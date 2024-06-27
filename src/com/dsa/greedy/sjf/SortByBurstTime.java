package com.dsa.greedy.sjf;

import java.util.*;

public class SortByBurstTime implements Comparator<int[]> {

	public int compare(int[] a, int[] b) {

		return a[1] - b[1];

	}

}

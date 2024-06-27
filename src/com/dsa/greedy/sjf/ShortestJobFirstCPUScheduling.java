package com.dsa.greedy.sjf;

import java.util.*;

public class ShortestJobFirstCPUScheduling {

	public static void main(String[] args) {
		int[] at = { 1, 1 };
		int[] bt = { 4, 3 };
		System.out.print(sjf(at.length, at, bt));

	}

	public static float sjf(int n, int[] arrivalTime, int[] burstTime) {
		int[][] a = new int[n][2];

		for (int i = 0; i < n; i++) {
			a[i][0] = arrivalTime[i];
			a[i][1] = burstTime[i];
		}

		Arrays.sort(a, (x, y) -> x[0] - y[0]);
		PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[1] - y[1]);

		int i = 0;
		float waitingT = 0;

		while (i < n && a[0][0] == a[i][0])
			pq.add(a[i++]);

		int t = pq.peek()[0];

		while (!pq.isEmpty()) {
			int times[] = pq.poll();
			waitingT += t - times[0];
			t += times[1];

			while (i < n && t >= a[i][0]) {
				pq.add(a[i]);
				i++;
			}

		}

		return (float) waitingT / n;

	}

}

package com.dsa.stackqueue;

public class TwoStacks {

	int[] arr;
	int size;
	int top1, top2;

	public TwoStacks(int s) {
		this.size = s;
		arr = new int[s];
		top1 = s / 2 + 1;
		top2 = s / 2;
	}

	// Push in stack 1.
	public void push1(int num) {
		if (top1 > 0) {
			top1--;
			arr[top1] = num;
		} else
			return;

	}

	// Push in stack 2.
	public void push2(int num) {
		if (top2 < size - 1) {
			top2++;
			arr[top2] = num;
		} else
			return;

	}

	// Pop from stack 1 and return popped element.
	public int pop1() {
		if (top1 <= size / 2) {
			int x = arr[top1];
			top1++;
			return x;
		}
		return -1;

	}

	// Pop from stack 2 and return popped element.
	public int pop2() {
		if (top2 >= size / 2 + 1) {
			int x = arr[top2];
			top2--;
			return x;
		}
		return -1;

	}

}

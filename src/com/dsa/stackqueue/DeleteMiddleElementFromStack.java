package com.dsa.stackqueue;

import java.util.*;

public class DeleteMiddleElementFromStack {

	public static void main(String[] args) {
		Stack<Integer> st = new Stack<Integer>();
		st.push(1);
		st.push(2);
		st.push(3);
		st.push(4);
		st.push(5);
		deleteMiddle(st, st.size());
	}

	public static void deleteMiddle(Stack<Integer> inputStack, int N) {
		Stack<Integer> tempStack = new Stack<>();
		int count = 0;

		// Reducing N by 1 to make sure that for even terms, first middle is removed
		N = N - 1;

		// Storing elements from input stack to temporary stack
		while (count < N / 2) {
			tempStack.push(inputStack.peek());
			inputStack.pop();
			count = count + 1;
		}

		// Deleting the middle element
		inputStack.pop();

		// Storing elements back to input stack
		while (!tempStack.empty()) {
			inputStack.push(tempStack.peek());
			tempStack.pop();
		}

	}

}

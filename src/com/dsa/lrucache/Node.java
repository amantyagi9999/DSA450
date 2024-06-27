package com.dsa.lrucache;

public class Node {
	Node prev;
	Node next;
	int key;
	int value;

	Node(int k, int v) {
		this.key = k;
		this.value = v;
	}

}

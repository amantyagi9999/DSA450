package com.dsa.lrucache;

import java.util.*;

public class LRUCache {

	Node head = new Node(0, 0);
	Node tail = new Node(0, 0);
	Map<Integer, Node> map = new HashMap<Integer, Node>();
	int cap;

	LRUCache(int capacity) {
		capacity = cap;
		head.next = tail;
		tail.prev = head;

	}

	public int get(int key) {
		if (map.containsKey(key)) {
			Node node = map.get(key);
			remove(node);
			insert(node);
			return node.value;
		} else
			return -1;

	}

	public void put(int key, int value) {
		if (map.containsKey(key)) {
			remove(map.get(key));
		}

		if (map.size() == cap) {
			remove(tail.prev);
		}
		insert(new Node(key, value));

	}

	public void remove(Node node) {
		map.remove(node.key);
		node.prev.next = node.next;
		node.next.prev = node.prev;
	}

	public void insert(Node node) {
		map.put(node.key, node);
		Node headnext = head.next;
		head.next = node;
		node.prev = head;
		headnext.prev = node;
		node.next = headnext;

	}

}

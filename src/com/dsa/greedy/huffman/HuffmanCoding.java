package com.dsa.greedy.huffman;

import java.util.*;

public class HuffmanCoding {

	public static void main(String[] args) {
		String str = "abc";
		int[] f = { 5, 6, 3, 1 };
		System.out.print(huffmanCodes(str, f, f.length));
	}

	public static ArrayList<String> huffmanCodes(String S, int f[], int N) {
		PriorityQueue<Node> heap = new PriorityQueue<>((a, b) -> {
			if (a.data == b.data) {
				return 1;
			}
			return a.data - b.data;
		});

		for (int i = 0; i < f.length; i++) {
			heap.add(new Node(f[i], null, null));
		}
		while (heap.size() >= 2) {
			Node temp1 = heap.remove();
			Node temp2 = heap.remove();
			heap.add(new Node(temp1.data + temp2.data, temp1, temp2));
		}
		Node tree = heap.remove();
		ArrayList<String> ans = new ArrayList<>();
		findCode(tree, "", ans);
		return ans;
	}

	public static void findCode(Node root, String str, ArrayList<String> ans) {
		if (root == null)
			return;
		if (root.left == null && root.right == null) {
			ans.add(str);
			return;
		}
		findCode(root.left, str + "0", ans);
		findCode(root.right, str + "1", ans);
	}
}

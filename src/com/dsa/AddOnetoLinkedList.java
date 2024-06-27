package com.dsa;

public class AddOnetoLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	public static int helper(LinkedListNode temp) {
		int carry = 1;
		if (temp.next == null) {
			return 1;
		}
		carry = helper(temp.next);
		temp.data = temp.data + carry;
		if (temp.data < 10) {
			return 0;
		}
		temp.data = 0;
		return 1;
	}

	public static LinkedListNode addOneToList(LinkedListNode head) {
		int carry = 0;
		carry = helper(head);
		if (carry == 1) {
			LinkedListNode newNode = new LinkedListNode(1);
			newNode.next = head;
			return newNode;
		}
		return head;
	}

}

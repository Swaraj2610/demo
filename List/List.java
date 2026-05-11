package com.example.demo.List;

public class List {
	static class ListNode {
		int val;
		ListNode next;

		ListNode(int val) {
			this.val = val;
		}
	}
	
// detect cycle
	public static boolean detect(ListNode head) {
		if (head == null)
			return false;

		ListNode slow = head, fast = head;
		while (fast != null & fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			if (slow == fast)
				return true;
		}

		return false;
	}
//reverseList
	public static ListNode reverseList(ListNode head) {
		ListNode prev = null;
		while (head != null) {
			ListNode next = head.next;
			head.next = prev;
			prev = head;
			head = next;
		}
		return prev;
	}
//print list
	public static void printList(ListNode node) {
		ListNode curr = node;
		while (curr != null) {
			System.out.print(curr.val + (curr.next != null ? "->" : ""));
			curr = curr.next;
		}
		System.out.println();
	}
	
	
	
//	merge two sortedlist
	
	public static ListNode mergeSortedList(ListNode l1,ListNode l2) {
		 ListNode dummy=new ListNode(0);
		 ListNode curr=dummy;
		 
		 while(l1!=null && l2!=null) {
			 if(l1.val<l2.val) {
				 curr.next=l1;
				 l1=l1.next;
			 }else {
				 curr.next=l2;
				 l2=l2.next;
			 }
			 curr=curr.next;
		 }
		 
		 curr.next=l1!=null?l1:l2;
		 
		 return dummy.next;
		
	}

	public static void main(String[] args) {
		ListNode head = new ListNode(1);
		head.next = new ListNode(2);
		head.next.next = new ListNode(3);
		head.next.next.next = new ListNode(4);
	

		System.out.println("Original List:");
		printList(head);

		ListNode reversedHead = reverseList(head);

		System.out.println("Reversed List:");
		printList(reversedHead);

		System.out.println("is cycle present:"+ detect(head));
		
		ListNode a = new ListNode(1);
		a.next = new ListNode(2);
		a.next.next = new ListNode(3);
		a.next.next.next = new ListNode(4);

		// List B
		
		ListNode b = new ListNode(5);
		b.next = new ListNode(6);
		b.next.next = new ListNode(7);
		a.next.next.next = new ListNode(8);
		ListNode result = mergeSortedList(a, b);
		
		System.out.println("merged sorted lists: ");
		printList(result);
	}
}

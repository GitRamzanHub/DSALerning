package dsa_codingg.linkedlist;

public class ReorderLinkedList {
	static class ListNode{
		int data;
		ListNode next;
		
		public ListNode(int data) {
			this.data = data;
			this.next = null;
		}
	}
	public static void main(String[] args) {
		
		ListNode head = new ListNode(1);
		ListNode node2 = new ListNode(2);
		ListNode node3 = new ListNode(3);
		ListNode node4 = new ListNode(4);
		ListNode node5 = new ListNode(5);
		
		head.next = node2;
		node2.next = node3;
		node3.next = node4;
		node4.next = node5;
		
		printLL(head);
		
		head = reorderLinkedList(head);
		
		System.out.println("After Reordering Linked List");
		
		printLL(head);
	
	}
	// f         f
	// s    s
	// 1--> 2--> 3--> 4--> null
	
	public static ListNode reorderLinkedList(ListNode head) {
		if(head == null || head.next == null) {
			return head;
		}
		
		ListNode slow = head;
		ListNode fast = head;

		// find the middle of the linked list
		while(fast.next != null && fast.next.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		
		// seperate the two half
		ListNode secondHalfStart = slow.next;
		slow.next = null; // mark to have the individual linked list
		
		// reverse 2nd Linked list
		ListNode secondHalf = reverseList(secondHalfStart);
		
		ListNode first = head;
		ListNode second = secondHalf;
		
		while(second != null) {
			// preserve the next node before changing the link
			ListNode firstNext = first.next;
			ListNode secondNext = second.next;
			
			// connect first to second and second to first's next
			first.next = second;
			second.next = firstNext;
			
			first = firstNext;
			second = secondNext;
		}
		
		return head;
		
	}
	// 1 --> 2 --> 3 --> null
	public static ListNode reverseList(ListNode head) {
		ListNode temp = head;
		ListNode prev = null;
		while(temp != null) {
			ListNode next = temp.next;
			
			temp.next = prev;
			prev = temp;
			temp = next;
		}
		
		return prev;
	}
	
	public static void printLL(ListNode head) {
		ListNode temp = head;
		
		while(temp != null) {
			System.out.print(temp.data);
			if(temp.next != null) {
				System.out.print(" --> ");
			}
			temp = temp.next;
		}
		
		System.out.println(" --> null");
	}

}

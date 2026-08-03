package dsa_codingg.linkedlist;

public class ReverseLinkedList {
	public static void main(String[] args) {
		
		int arr[] = {10,20,30,40,50,60};
		
		Node head = DeletionLinkedList.convertArrToLinkedList(arr);
		DeletionLinkedList.printLinkedList(head);
		
		
		// Reverse Linked List
		System.out.println("<--------------------- Reverse Linked List ------------------------>");
		head = reverseList(head);
		DeletionLinkedList.printLinkedList(head);
	}
	
	public static Node reverseList(Node head) {
		Node temp = head;
		Node prev = null;
		
		while(temp != null) {
			Node front = temp.next;
			
			temp.next = prev;
			prev = temp;
			temp = front;
		}
		
		return prev;
	}
}

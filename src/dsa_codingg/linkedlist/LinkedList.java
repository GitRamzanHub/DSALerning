package dsa_codingg.linkedlist;

public class LinkedList {
	
	public static void main(String[] args) {
		
		Node head = new Node(5);
		Node sec = new Node(15);
		Node third = new Node(25);
		Node tail = new Node(35);
		
		head.next = sec;
		sec.next = third;
		third.next = tail;
		
		Node first = new Node(1);
		first.next = head;
		head = first;
		
		printLinkedList(head);
		
		System.out.println();
	}

	private static void printLinkedList(Node head) {
		// TODO Auto-generated method stub
		Node temp = head;
		
		while(temp != null) {
			System.out.print(temp.data+" --> ");
			temp = temp.next;
		}
		System.out.print("null");
		System.out.println();
		
	}
	
	
	

}

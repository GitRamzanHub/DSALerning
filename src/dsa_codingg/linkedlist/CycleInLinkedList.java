package dsa_codingg.linkedlist;

public class CycleInLinkedList {
	
	public static void main(String[] args) {
		Node head = new Node(10);
		head.next = new Node(20);
		head.next.next = new Node(30);
		head.next.next.next = new Node(40);
		head.next.next.next.next = new Node(50);
		
		head.next.next.next.next.next = head.next;
		
		if(isCyclePresent(head)) {
			System.out.println("Yes");
		}else {
			System.out.println("No");
		}
		
		printLinkedList(head);
	}
	
	private static boolean isCyclePresent(Node head) {
		Node slow = head;
		Node fast = head;
		
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			
			if(fast == slow) {
				return true;
			}
		}
		
		return false;
	}
	
	private static void printLinkedList(Node head) {
		Node temp = head;
		
		while(temp != null) {
			System.out.print(temp.data);
			
			if(temp.next != null) {
				System.out.print("--> ");
			}
			
			temp = temp.next;
		}
		
		System.out.println("--> null");
	}

}

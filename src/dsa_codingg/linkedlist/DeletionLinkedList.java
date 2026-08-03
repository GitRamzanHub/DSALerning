package dsa_codingg.linkedlist;

public class DeletionLinkedList {
	
	public static void main(String[] args) {
		int arr[] = {10,20,30,40};
		Node head = convertArrToLinkedList(arr);
		System.out.println("<----------------------- Initial Linked List ----------------------->");
		printLinkedList(head);
		
		
		// delete head
		System.out.println("<----------------------- Delete Head ----------------------->");
		//head = deleteHead(head);
		printLinkedList(head);
		
		// delete head
		System.out.println("<----------------------- Delete Last Node ----------------------->");
		//head = deleteLastNode(head);
		printLinkedList(head);
		
		// delete any index
		System.out.println("<------------------------ Delete any index ------------------------->");
		int i = 5;
		head = deleteAnyIndex(head, i);
		printLinkedList(head);
	}
	
	private static Node deleteAnyIndex(Node head, int idx) {
		
		if(head == null) {
			return null;
		}
		
		if(idx < 1) {
			return head;
		}
		
		if(idx == 1) {
			return head.next;
		}
		
		int cnt = 0;
		Node current = head;
		Node prev = null;
		
		while(current != null) {
			cnt++;
			
			if(cnt == idx) {
				prev.next = prev.next.next;
				break;
			}
			
			prev = current;
			current = current.next;
		}
		return head;
	}
	
	private static Node deleteLastNode(Node head) {
		if(head == null) {
			return null;
		}
		
		if(head.next == null) {
			return null;
		}
		
		Node temp = head;
		
		while(temp.next.next != null) {
			temp = temp.next;
		}
		temp.next = null;
		
		return head;
	}
	
	private static Node deleteHead(Node head) {
		if(head == null) {
			return null;
		}
		return head.next;
		
	}
	
	public static Node convertArrToLinkedList(int[] arr) {
		// TODO Auto-generated method stub
		Node head = new Node(arr[0]);
		Node current = head;
		
		for(int i=1; i<arr.length; i++) {
			Node newNode = new Node(arr[i]);
			current.next = newNode;
			current = newNode;
		}
		return head;
	}
	
	public static void printLinkedList(Node head) {
		Node current = head;
		
		while(current != null) {
			System.out.print(current.data);
			
			if(current.next != null) {
				System.out.print("--> ");
			}
			current = current.next;
			
		}
		System.out.println("--> null");
	}

}

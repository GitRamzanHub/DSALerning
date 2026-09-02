package dsa_codingg.linkedlist;

public class ReverseInGroupOfK {

	public static void main(String[] args) {
		
		int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		Node head = convertArrayToLinkedList(arr);
		printLinkedList(head);
		int k = 2;
		
		Node newHead = reverseKGroup(head, k);
		
		printLinkedList(newHead);
	}
	
	private static Node reverseKGroup(Node head, int k) {
		// TODO Auto-generated method stub
		
		Node temp = head;
		Node prevNode = null;
		Node nextNode = null;
		
		while(temp != null) {
			
			Node kthNode = getKthNode(temp, k);
			
			if(kthNode == null) {
				if(prevNode != null) 
					prevNode.next = temp;
				break;
			}
			nextNode = kthNode.next;
			kthNode.next = null;
			
			reverseLinkedList(temp);
			
			if(temp == head) head = kthNode;
			else prevNode.next = kthNode;
			
			prevNode = temp;
			temp = nextNode;
			
		}
		return head;
	}

	public static Node getKthNode(Node temp, int k) {
		
		k -= 1;
		while(temp != null && k > 0) {
			k--;
			temp = temp.next; 
		}
		
		return temp;
	}
	
	private static void printLinkedList(Node head) {
		Node temp = head;
		
		while(temp != null) {
			System.out.print(temp.data);
			
			if(temp.next != null) System.out.print("--> ");
			
			temp = temp.next;
		}
		
		System.out.println("--> null");
	}
	
	private static Node convertArrayToLinkedList(int arr[]) {
		if(arr.length <= 0) {
			return null;
		}
		
		if(arr.length == 1 ) {
			return new Node(arr[0]);
		}
		
		Node head = new Node(arr[0]);
		Node current = head;
		
		for(int i=1; i<arr.length; i++) {
			Node temp = new Node(arr[i]);
			current.next = temp;
			current = temp;
		}
		return head;
	}
	

	private static Node reverseLinkedList(Node head) {
		// TODO Auto-generated method stub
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

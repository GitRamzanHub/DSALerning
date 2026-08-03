package dsa_codingg.linkedlist;


public class MiddleOfLinkedList {
	
	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50};
		
		Node head = convertArrayToLinkedList(arr);
		printLinkedList(head);
		
		// find the middle node of linked list
		Node middle = findMiddleNode(head);
		
		System.out.println("Middle of Linked list "+middle.data);
	}
	
	// TC --> O(n)
	private static Node findMiddleNode(Node head) {
		Node temp = head, slow = head, fast = head;
		
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}		
		return slow;
	} 
	
	
	// TC --> O(n+n/2)
	/*private static Node findMiddleNode(Node head) {
		int len = 0;
		Node temp = head;
		while(temp != null) {
			len++;
			temp = temp.next;
		}
		
		System.out.println(len);
		
		temp = head;
		int midNode = (len/2) + 1;
		
		while(temp != null) {
			midNode = midNode - 1;
			
			if(midNode == 0) {
				break;
			}
			
			temp = temp.next;
			
		}
		
		return temp;
	}*/
	
	
	private static Node convertArrayToLinkedList(int arr[]) {
		if(arr.length <= 0) {
			return null;
		}
		
		if(arr.length == 1) {
			return new Node(arr[0]);
		}
		
		Node head = new Node(arr[0]);
		Node current = head;
		
		for(int i=1; i<arr.length; i++) {
			Node newNode = new Node(arr[i]);
			current.next = newNode;
			current = newNode;
		}
		
		return head;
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

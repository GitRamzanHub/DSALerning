package dsa_codingg.linkedlist;

public class RemoveNthNodeFromEnd {
	
	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50,60};
		
		Node head = convertArrayToLinkedList(arr);
		printLinkedList(head);
		
		// Remove Nth Node From end of Linked List
		
		int idx = 1;
		System.out.println("<----------- Delete Third Node From End ---------->");
		// head = removeNthNodeFromEnd(head, idx);
		head = optimalRemoveNthNodeFromEnd(head, idx);
		printLinkedList(head);
	}
	
	// Optimal approch
	private static Node optimalRemoveNthNodeFromEnd(Node head, int index) { //4
		Node slow = head;
		Node fast = head;
		//    s
		// 10 20 30 40 50 60
		//                f
		// move fast pointer till index;
		while(index >= 1) {
			fast = fast.next;
			index--;
		}
		
		if(fast == null) {
			return head.next;
		}		
		
		while(fast.next != null) {
			slow = slow.next;
			fast = fast.next;
		}
		
		slow.next = slow.next.next;
		
		return head;
	}
	
	// Brute Force Approch
	private static Node removeNthNodeFromEnd(Node head, int index) {
		// find the len of the complete linked list
		int len = 0;
		
		Node temp = head;
		
		while(temp != null) {
			len++;
			temp = temp.next;
		}
		
		// find the target node to be deleted (it always -1 from the given node)
		int target = (len - index);	
		
		if(target == 0) {
			return head.next;
		}
		
		temp = head;
		
		while(temp != null) {
			target--;			
			if(target == 0) {
				temp.next = temp.next.next;
				break;
			}		
			temp = temp.next;
		}
		
		return head;
	}
	
	private static Node convertArrayToLinkedList(int arr[]) {
		
		Node head = new Node(arr[0]);
		Node temp = head;
		
		for(int i=1; i<arr.length; i++) {
			Node newNode = new Node(arr[i]);
			temp.next = newNode;
			temp = newNode;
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

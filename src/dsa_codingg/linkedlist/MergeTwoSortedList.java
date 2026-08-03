package dsa_codingg.linkedlist;

public class MergeTwoSortedList {
	
	public static void main(String[] args) {
		int arr1[] = {2,4,8,10};
		int arr2[] = {1,3,3,6,11,14};
		
		Node head1 = convertArrayToLinkedList(arr1);
		Node head2 = convertArrayToLinkedList(arr2);
		
		System.out.println("<------------------ Linked List 1 -----------------> ");
		printLinkedList(head1);
		
		System.out.println("<------------------ Linked List 2 -----------------> ");
		printLinkedList(head2);
		
		System.out.println("<------------------ Merge Two Sorted Linked List ----------------->");
		Node head = mergeTwoSortedLinkedList(head1, head2);
		printLinkedList(head);
	}
	
	private static Node mergeTwoSortedLinkedList(Node h1, Node h2) {
		Node t1 = h1;
		Node t2 = h2;
		
		Node dummyNode = new Node(-1);
		Node temp = dummyNode;
		
		while(t1 != null && t2 != null) {
			
			if(t1.data < t2.data) {
				temp.next = t1;
				temp = t1;
				t1 = t1.next;
			}else {
				temp.next = t2;
				temp = t2;
				t2 = t2.next;
			}
		}
		
		if(t1 != null) temp.next = t1;
		else if(t2 != null) temp.next = t2;
		
		return dummyNode.next;
		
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

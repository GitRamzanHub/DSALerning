package dsa_codingg.linkedlist;

public class LinkedListSearch {

	public static void main(String[] args) {
		int arr[] = {10, 20, 30, 40, 50};
		Node head = convertArrayToLinkedList(arr);		
		printLinkedList(head);
		
		// search node & return index;
		int ele = 60;
		int result = searchElement(head, ele);
		System.out.println("Element "+ele+" found at index "+result);
	}
	
	private static int searchElement(Node head, int element) {
		
		if(head == null) {
			return -1;
		}
		
		int idx = 1; 
		Node temp = head;
		while(temp != null) {			
			if(temp.data == element) {
				return idx;
			}			
			idx++;
			temp = temp.next;
		}
		
		return -1;		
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

	private static Node convertArrayToLinkedList(int[] arr) {
		// TODO Auto-generated method stub
		if(arr.length <= 0) {
			return null;
		}
		
		if(arr.length == 1) {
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
}

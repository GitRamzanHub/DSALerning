package dsa_codingg.linkedlist;

public class ListCounter {
	
	public static void main(String[] args) {
		
		int arr[] = {10, 20, 30, 40, 50};
		
		Node head = convertArrToLinkedList(arr);
		
		System.out.println("<--------------------- print all node in linked list --------------------->");
		printLinkedList(head);
		
		// count the number of linkedList Node
		System.out.println("<--------------------- countin all linked list node --------------------->");
		countLinkedListNode(head);
		
		
		// find the sum of all node
		System.out.println("<--------------------- Sum of all node --------------------->");
		getSumOfAllNode(head);
		
		
		// insert at beginning
		
		System.out.println("<--------------------- Insertin new Node at beginning --------------------->");
		int data = 5;
		Node newHead = insertAtBeginning(head, data);
		printLinkedList(newHead);
		
		// insert at end
		System.out.println("<--------------------- Insert at end of the linked list ---------------------->");
		int endNode = 100;
		Node newNode2 = insertAtEnd(head, endNode);
		printLinkedList(newNode2);
		
		// insert at specific index
		System.out.println("<--------------------- Insert at specific index of linked list ---------------------->");
		int array[] = {10, 20, 30, 40};
		Node node = convertArrToLinkedList(array);
		printLinkedList(node);
		// Case 1: Insert at Position 0 (Beginning)
		// Insert 5 at index 0
//		int newElement = 5;
//		node = insertAtBeginning(node, newElement);
//		printLinkedList(node);
//		
		// insert at given index
		int element = 50;
		int index = 4;
		node = insertAtGivenIndex(node, element, index);
		printLinkedList(node);
		
	}
	
	private static Node insertAtGivenIndex(Node head, int data, int idx) {
		if(idx < 0) {
			return head;
		}
		
		if(idx == 0) {
			Node newNode = new Node(data);
			newNode.next = head;
			return newNode;
		}
		
		Node temp = head;
		int count = 0;
		
		while(temp != null && count<idx-1) {
			temp = temp.next;
			count++;
		}
		
		if(temp == null) {
			return head;
		}
		
		Node newNode = new Node(data);
		newNode.next = temp.next;
		temp.next = newNode;
		return head;
	}
	
	private static Node insertAtBeginning(Node head, int data) {
		Node newNode = new Node(data);
		newNode.next = head;
		head = newNode;
		return head;
	}
	
	private static Node insertAtEnd(Node head, int data) {
		Node newNode = new Node(data);
		
		// Empty case
		if(head == null) {
			return newNode;
		}
		
		Node current = head;
		// 10->20->30->40->null
		// hc->c ->c-> c
		while(current.next != null) {
			current = current.next;
		}
		current.next = newNode;
		return head;		
	}
	
//	private static Node insertAtBeginning(Node head, int data) {
//		Node newNode = new Node(data);
//		newNode.next = head;
//		head = newNode;
//		
//		return head;
//	}
	
	private static void getSumOfAllNode(Node head) {
		
		if(head == null) {
			System.out.println("Sum is 0, because linked list is empty");
			return;
		}
		
		int sum = 0;
		
		Node current = head;
		while(current != null) {
			sum += current.data;
			current = current.next;
		}
		
		System.out.println("Sum : "+sum);
		
	}
	
	private static void countLinkedListNode(Node head) {
		int count = 0;
		
		if(head == null) {
			System.out.println("Linked list is empty!");
			return;
		}
		
		Node current = head;
		
		while(current != null) {
			count++;
			current = current.next;
		}
		
		System.out.println("Linked list Node is : "+count);
	}
	
	private static void printLinkedList(Node head) {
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

	private static Node convertArrToLinkedList(int[] arr) {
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

}

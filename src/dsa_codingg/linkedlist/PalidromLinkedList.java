package dsa_codingg.linkedlist;

public class PalidromLinkedList {
	
	public static void main(String[] args) {
		int arr[] = {1,2,3,4,4,3,2,1};
		Node head = convertArrayToLinkedList(arr);
		printLinkedList(head);
		
		boolean isPalindrome = isPalindrome(head);
		System.out.println("is linked list is palindrom : "+ isPalindrome);
		
		printLinkedList(head);
	}
	
	private static boolean isPalindrome(Node head) {
		
		// if head is null or head next is null it is always palindrome linked list
		if(head == null || head.next == null) {
			return true;
		}
		
		Node slow = head;
		Node fast = head;
		
		while(fast.next != null && fast.next.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		
		Node newHead = reverseLinkedList(slow.next);
		
		System.out.println("Inside isPalindrome "); 
		printLinkedList(newHead);
		
		Node first = head;
		Node second = newHead;
		
		while(second != null) {
			if(first.data != second.data) {
				reverseLinkedList(newHead);
				return false;
			}
			first = first.next;
			second = second.next;
		}
		
		reverseLinkedList(newHead);
		return true;
			
	}
	
	private static Node reverseLinkedList(Node head) {
		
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
		if(head == null) {
			System.out.println("null");
		}
		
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

package dsa_codingg.doublylinkedlist;

public class InsertAtTail {
	public static void main(String[] args) {
		int arr[] = {10, 20, 30, 40};
		
		DNode head = convertArrayToDLL(arr);
		
		printDLL(head);
		printDLLBackward(head);
		
		head = insertAtTail(head, 50);
		
		printDLL(head);
		printDLLBackward(head);
	}
	
	public static DNode insertAtTail(DNode head, int data) {
		if(head == null) {
			DNode newNode = new DNode(data);
			return newNode;
		}
		DNode temp = head;
		
		while(temp.next != null) {
			temp = temp.next;
		}
		
		DNode newNode = new DNode(data);
		temp.next = newNode;
		newNode.prev = temp;
		
		return head;
	}
	
	public static DNode convertArrayToDLL(int arr[]) {
		
		if(arr.length == 0) {
			return null;
		}
		
		DNode head = new DNode(arr[0]);
		DNode temp = head;
		for(int i=1; i<arr.length; i++) {
			DNode newNode = new DNode(arr[i]);
			temp.next = newNode;
			newNode.prev = temp;
			
			temp = newNode;
		}
		
		return head;
	}
	
	public static void printDLL(DNode head) {
		DNode temp = head;
		while(temp != null) {
			
			System.out.print(temp.data);
			
			if(temp.next != null) {
				System.out.print(" --> ");
			}
			
			temp= temp.next;
		}
		System.out.println(" --> null");
	}
	
	public static void printDLLBackward(DNode head) {
		
		DNode temp = head;
		
		while(temp.next != null) {
			temp = temp.next;
		}
		
		while(temp != null) {
			
			System.out.print(temp.data);
			
			if(temp.prev != null) {
				System.out.print(" --> ");
			}
			
			temp= temp.prev;
		}
		System.out.println(" --> null");
	}
}

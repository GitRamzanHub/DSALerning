package dsa_codingg.doublylinkedlist;

public class InsertAtHead {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40};
		
		DNode head = convertArrayToDoublyLinkedList(arr);
		
		printForward(head);
		printBackward(head);
		
		head = insertAtHead(head, 5);
		
		printForward(head);
		printBackward(head);
	}
	
	public static DNode insertAtHead(DNode head, int data) {
		DNode newNode = new DNode(data);
		newNode.next = head;
		head.prev = newNode;
		
		return newNode;
	}
	
	public static DNode convertArrayToDoublyLinkedList(int arr[]) {
		
		if(arr.length == 0){
			return null;
		}
		
		DNode head = new DNode(arr[0]);
		DNode temp = head;
		for(int i=1; i<arr.length; i++) {
			DNode newDNode = new DNode(arr[i]);
			newDNode.prev = temp;
			temp.next = newDNode;
			temp = newDNode;
		}
		
		return head;
	}
	
	public static void printForward(DNode head) {
		DNode temp = head;
		
		while(temp != null) {
			System.out.print(temp.data);
			
			if(temp.next != null) {
				System.out.print(" --> ");
			}
			
			temp = temp.next;
		}
		System.out.println(" --> null");
	}
	
	public static void printBackward(DNode head) {
		DNode temp = head;
		
		// move the temp cursor to end
		while(temp.next != null) {
			temp = temp.next;
		}
		
		while(temp != null) {
			System.out.print(temp.data);
			if(temp.prev != null) {
				System.out.print(" --> ");
				
			}
			temp = temp.prev;
		}
		System.out.println(" --> null ");
	}
}

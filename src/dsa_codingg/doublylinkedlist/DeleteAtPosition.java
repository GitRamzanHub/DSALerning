package dsa_codingg.doublylinkedlist;

// 9755356046

public class DeleteAtPosition {
	public static void main(String[] args) {
		int arr[] = {10,20,30,40};
		DNode head = convertArrayToDLL(arr);
		printDLL(head);
		int position = 5;
		head = deleteAtPosition(head, position);
		printDLL(head);
	}
	// 1  2  3  4  5
	// 10 20 30 40 50
	//    t
	// 2
	
	public static DNode deleteAtPosition(DNode head, int position) {
		
		if(head == null) {
			return null;
		}
		
		if(position == 1) {
			DNode newHead = head.next;
				
			if(newHead != null) {
				newHead.prev = null;
			}
			
			return newHead;
		}
		
		int counter = 1;
		DNode temp = head;
		
		while(temp != null) {
		 
			if (counter == position - 1) {

	            if (temp.next == null) {
	            	System.out.println("out of the linked list position!");
	                return head; // position doesn't exist
	            }

	            temp.next = temp.next.next;

	            if (temp.next != null) {
	                temp.next.prev = temp;
	            }

	            break;
	        }
			
			counter++;
			temp = temp.next;
		}
		
		return head;
		
	}
	
	public static DNode convertArrayToDLL(int[] arr) {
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
			
			temp = temp.next;
		}
		
		System.out.println(" --> null");
	}
}

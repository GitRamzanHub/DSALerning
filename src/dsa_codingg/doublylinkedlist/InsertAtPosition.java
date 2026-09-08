package dsa_codingg.doublylinkedlist;

public class InsertAtPosition {
	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40 };

		DNode head = convertArrayToDLL(arr);
		printDLL(head);

		head = insertAtPosition(head, 15, 5);
		printDLL(head);
	}

	public static DNode insertAtPosition(DNode head, int data, int index) {

		if (head == null) {
			DNode newNode = new DNode(data);
			return newNode;
		}
		
		if(index == 1) {
			DNode newNode = new DNode(data);
			newNode.next = head;
			head.prev = newNode;
			
			return newNode;
		}
		// 1 2 0 3 4 5
		// 10 20 15 30 40 50
		// t n n

		
		  DNode temp = head; 
		  int counter = 1; 
		  while(temp != null){
		  
			  if(index-counter == 1){ // write logic here 
			      DNode newNode = new DNode(data);
				  DNode nextNode = temp.next;
				  
				  temp.next = newNode; 
				  newNode.prev = temp;
				  
				  newNode.next = nextNode; 
				  nextNode.prev = newNode; 
				  break; 
			   } 
			  
			  counter++; 
			  temp = temp.next; 
		 
		  }
		return head;
		 
	}

	public static void printDLL(DNode head) {
		DNode temp = head;

		while (temp != null) {
			System.out.print(temp.data);

			if (temp.next != null) {
				System.out.print(" --> ");
			}

			temp = temp.next;
		}

		System.out.println(" --> null");
	}

	public static DNode convertArrayToDLL(int[] arr) {
		if (arr.length == 0) {
			return null;
		}

		// 10 20 30 40 50

		DNode head = new DNode(arr[0]);
		DNode temp = head;
		for (int i = 1; i < arr.length; i++) {
			DNode newNode = new DNode(arr[i]);
			temp.next = newNode;
			newNode.prev = temp;
			temp = newNode;
		}
		return head;
	}
}
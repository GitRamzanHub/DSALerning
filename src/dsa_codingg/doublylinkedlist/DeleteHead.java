package dsa_codingg.doublylinkedlist;

public class DeleteHead {
	public static void main(String[] args) {
		int arr[] = {10,20,30,40};
		
		DNode head = convertArrayToDLL(arr);
		
		printDLL(head);
		
		System.out.println("After Deleting head... ");
		System.out.println();
		
		head = deleteHead(head);
		printDLL(head);
	}
	
	public static DNode deleteHead(DNode head) {
		if(head == null || head.next == null) {
			return null;
		}
		
		DNode nextNode = head.next;
		nextNode.prev = null;
		
		return nextNode;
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
	
	public static DNode convertArrayToDLL(int[] arr) {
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
}

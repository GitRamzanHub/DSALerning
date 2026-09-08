package dsa_codingg.doublylinkedlist;

public class DeleteTail {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40};
		
		DNode head = convertArrayToDLL(arr);
		
		printDLL(head);
		
		System.out.println("After Deleting Tail");
		
		head = deleteTail(head);
		
		printDLL(head);
	}
	
	public static DNode deleteTail(DNode head) {
		DNode temp = head;
		
		if(head == null || head.next == null) {
			return null;
		}
		
		while(temp.next.next != null) {
			temp = temp.next;
		}
		
		temp.next = null;
		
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

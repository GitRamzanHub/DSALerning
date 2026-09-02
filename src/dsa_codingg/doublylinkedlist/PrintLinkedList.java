package dsa_codingg.doublylinkedlist;

public class PrintLinkedList {

	public static void main(String[] args) {
		DNode node1 = new DNode(10);
		DNode node2 = new DNode(20);
		DNode node3 = new DNode(30);
		
		node1.prev = null;
		node1.next = node2;
		node2.prev = node1;
		node2.next = node3;
		node3.prev = node2;
		node3.next = null;
		
		DNode head = node1;
		
		printForward(head);
		printBackward(head);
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
		System.out.println(" --> ");
	}

	
}

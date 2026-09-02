package dsa_codingg.linkedlist;

public class AddingTwoLinkedList {
	public static void main(String[] args) {
		Node head1 = new Node(5);
		Node node2 = new Node(6);
		Node node3 = new Node(7);
		
		head1.next = node2;
		node2.next = node3;
		
		printLinkedList(head1);
		
		Node head2 = new Node(8);
		Node node5 = new Node(9);
		Node node6 = new Node(10);
		
		head2.next = node5;
		node5.next = node6;
		
		printLinkedList(head2);
		
		Node newNode = getSumLinkedList(head1, head2);
		
		printLinkedList(newNode);
	}
	
	public static Node getSumLinkedList(Node head1, Node head2) {
		Node dummyNode = new Node(-1);
		Node curr = dummyNode;
		
		Node temp1 = head1;
		Node temp2 = head2;
		
		int carry = 0;
		
		while(temp1 != null || temp2 != null) {
			int sum = carry ;
			if(temp1 != null ) sum += temp1.data;
			if(temp2 != null) sum += temp2.data;
			
			// creating new node for sum list
			Node newNode = new Node(sum % 10); // 16%10 = 6 // 18%10 = 8
			carry = sum / 10; // 16/10 = 1 // 18 / 10 = 1
			
			// move current to next node
			curr.next = newNode;
			curr = curr.next;
			
			
			// move both temp to next if not null
			if(temp1 != null) temp1 = temp1.next;
			if(temp2 != null) temp2 = temp2.next;
			
		}
		if(carry > 0) {
			Node newNode = new Node(carry);
			curr.next = newNode;
		}
		
		return dummyNode.next;
	}
	
	public static void printLinkedList(Node head) {
		Node temp = head;
		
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


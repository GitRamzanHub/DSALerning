package dsa_codingg.linkedlist;

public class StartNodeOfCycle {
	public static void main(String[] args) {
		Node head = new Node(10);
		head.next = new Node(20);
		head.next.next = new Node(30);
		head.next.next.next = new Node(40);
		head.next.next.next.next = new Node(50);
		
		//cyclic node point
		head.next.next.next.next = head.next;
		
		if(detectCycle(head)) {
			System.out.println("Linked List Cycle is present...");
		}else {
			System.out.println("Linked list cycle is not present...");
		}
		
		// return the node where cycle is start
		Node CycleNode = cycleStartNode(head);
		
		System.out.println("Cyclic Node is : "+CycleNode.data);
	}
	
	private static Node cycleStartNode(Node head) {
		Node slow = head;
		Node fast = head;
		
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			
		    if(slow == fast) {
		    	
		    	slow = head;
		    	
		    	while(slow != fast) {
		    		slow = slow.next;
		    		fast = fast.next;
		    	}
		    	
		    	return slow;
		    }
		    
		    
		}
		
		return null;
	}
	
	private static boolean detectCycle(Node head) {
		Node slow = head;
		Node fast = head;
		
		while(fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
			
			if(slow == fast) {
				return true;
			}
		}
		
		return false;
	}

}

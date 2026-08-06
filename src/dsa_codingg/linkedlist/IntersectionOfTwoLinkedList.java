package dsa_codingg.linkedlist;

import java.util.HashSet;
import java.util.Stack;

public class IntersectionOfTwoLinkedList {
	public static void main(String[] args) {
		Node common = new Node(4);
		common.next = new Node(6);
		common.next.next = new Node(2);
		
		Node head1 = new Node(3);
		head1.next = new Node(1);
		
		// connect to common
		head1.next.next = common;
		
		Node head2 = new Node(1);
		head2.next = new Node(2);
		head2.next.next = new Node(4);
		head2.next.next.next = new Node(5);
		
		// connect to common
		head2.next.next.next.next = common;
		
		System.out.println("Print Linked List 1");
		printLinkedList(head1);
		
		System.out.println("Print Linked List 2");
		printLinkedList(head2);
		
		// use of stack
		Node intersectionNode = findIntersectionNode(head1, head2);
		
		if(intersectionNode != null) {
			System.out.println(intersectionNode.data);
		}else {
			System.out.println("IntersectionNotFound");
		}
		
		// use of hashset O(N+M) TC		
		HashSet<Node> visitedNode = new HashSet<>();
		Node t1 = head1;
		while(t1 != null) {
			visitedNode.add(t1);
			t1 = t1.next;
		}
		
		Node t2 = head2;
		while(t2 != null) {
			if(visitedNode.contains(t2)) {
				System.out.println("Intersection found at: " + t2.data);
		        break;
			}
			t2 = t2.next;
		}
		
	}
	
	public static Node findIntersection(Node head1, Node head2) {
	    // Step 1: Get the lengths of both lists
	    int len1 = getLength(head1);
	    int len2 = getLength(head2);
	    
	    Node temp1 = head1;
	    Node temp2 = head2;
	    
	    // Step 2 & 3: Advance the pointer of the longer list
	    if (len1 > len2) {
	        int diff = len1 - len2;
	        for (int i = 0; i < diff; i++) {
	            temp1 = temp1.next;
	        }
	    } else {
	        int diff = len2 - len1;
	        for (int i = 0; i < diff; i++) {
	            temp2 = temp2.next;
	        }
	    }
	    
	    // Step 4: Move both pointers together until they match
	    while (temp1 != null && temp2 != null) {
	        if (temp1 == temp2) {
	            return temp1; // Found the intersection node
	        }
	        temp1 = temp1.next;
	        temp2 = temp2.next;
	    }
	    
	    return null; // No intersection found
	}

	// Helper method to calculate length of a linked list
	private static int getLength(Node head) {
	    int length = 0;
	    Node temp = head;
	    while (temp != null) {
	        length++;
	        temp = temp.next;
	    }
	    return length;
	}
	
	
	
	private static Node findIntersectionNode(Node head1, Node head2) {
		
		Node temp1 = head1;
		Node temp2 = head2;
		
		Stack<Node> stack = new Stack<>();
		
		// put all node in stack for first linked list
		while(temp1 != null) {
			stack.push(temp1);
			temp1 = temp1.next;
		}
		
		// now check temp2 (head2) node already contains in stack if present return that node
		while(temp2 != null) {
			
			if(stack.contains(temp2)) {
				return temp2;
			}
			
			temp2 = temp2.next;
			
		}
		
		return null;
	}
	
	
	private static void printLinkedList(Node head) {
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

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
		
		// SOLUTION 1: USE OF STACK
		Node intersectionNode = findIntersectionNode(head1, head2);
		
		if(intersectionNode != null) {
			System.out.println(intersectionNode.data);
		}else {
			System.out.println("IntersectionNotFound");
		}
		
		// SOLUTION 2: USE OF HASHSET O(N+M) TC		
		Node intersectionNode2 = findIntersectionNode2(head1, head2);
		
		if(intersectionNode2 != null) {
			System.out.println(intersectionNode.data);
		}else {
			System.out.println("IntersectionNotFound");
		}
		
		// SOLUTION 3: BASED ON LENGTH OF LINKEED LIST
		System.out.println("============================= Attempting Third Solutions =============================");
		Node intersection3 = findIntersectionNode3(head1, head2);
		
		if(intersection3 != null) {
			System.out.println(intersection3.data);
		}else {
			System.out.println("IntersectionNotFound");
		}
		
		// SOLUTION 4: OPTIMIZED APPROCH RETRAVERS WITH INTERCHANGE LINKED LIST
		Node intersectionNode4 = findIntersectionNode4(head1, head2);
		System.out.println("===================== ATTEPTING SOLUTION 4 ONE ITERATION ===================");
		if(intersectionNode4 != null) {
			System.out.println(intersectionNode4.data);
		}else {
			System.out.println("IntersectionNotFound");
		}
	
	}
	
	/* ============================ SOLUTION 1 ============================ */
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

	/* ============================ SOLUTION 2 ============================ */
	private static Node findIntersectionNode2(Node head1, Node head2) {
		// TODO Auto-generated method stub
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
		return null;
	}

	
	/* ============================ SOLUTION 3 ============================ */
	private static Node findIntersectionNode3(Node head1, Node head2) {
		// TODO Auto-generated method stub
		Node temp1 = head1;
		Node temp2 = head2;
		
		int len1 = getLength(temp1);
		int len2 = getLength(temp2);
		Node intersectionPoint3 = null;
		
		if(len1 < len2) {
			intersectionPoint3 = collisionNode(temp1, temp2, len2-len1);
		}else {
			intersectionPoint3 = collisionNode(temp2, temp1, len1-len2);
		}
		return intersectionPoint3;
	}
	
	private static Node collisionNode(Node t1, Node t2, int d) {		
		
		while(d != 0) {
			d -= 1;
			t2 = t2.next;
		}
		
		while(t1 != t2) {
			t1 = t1.next;
			t2 = t2.next;
		}
		
		return t1;
	}
	
	public static Node findIntersectionNode4(Node head1, Node head2) {
		
		if(head1 == null || head2 == null) return null;
		
		Node t1 = head1;
		Node t2 = head2;
		
		while(t1 != t2) {			
			t1 = t1.next;
			t2 = t2.next;			
			if(t1 == t2) return t1;			
			// interchange nodes
			if(t1 == null) t1 = head2;
			if(t2 == null) t2 = head1;
		}
		
		return t1;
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
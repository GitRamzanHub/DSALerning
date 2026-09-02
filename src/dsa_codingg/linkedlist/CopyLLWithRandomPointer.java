package dsa_codingg.linkedlist;

import java.util.HashMap;

public class CopyLLWithRandomPointer {
	public static void main(String[] args) {
		ListNode head = null;
		
		ListNode node1 = new ListNode(1);
		ListNode node2 = new ListNode(2);
		ListNode node3 = new ListNode(3);
		ListNode node4 = new ListNode(4);
		
		node1.next = node2;
		node2.next = node3;
		node3.next = node4;
		node4.next = null;
		
		node1.random = node3;
		node2.random = node1;
		node3.random = node4;
		node4.random = node2;
		
		head = node1;
		
		printLinkedList(head);
		
		// copy linked list using Hash Map
		HashMap<ListNode, ListNode> map = new HashMap();
		
		// store the newNode in hashmap
		ListNode temp = head;
		
		while(temp != null) {
			ListNode newNode = new ListNode(temp.data);
			
			map.put(temp, newNode);
			temp = temp.next;
		}
		
		// 2. 
		temp = head;
		ListNode copyHead = map.get(temp);
		ListNode copyTemp = copyHead;
		while(temp != null) {
			copyTemp.next = map.get(temp.next);
			copyTemp.random = map.get(temp.random);
			
			temp = temp.next;
			copyTemp = copyTemp.next;
		}
		System.out.println("<<<<<<<<<<<<<<<<<<<<<<<<<<< CopyNode >>>>>>>>>>>>>>>>>>>>>>>>>>>");
		printLinkedList(copyHead);
		
		/* =========================== OPTIMIZED APPROCH =========================== */
		ListNode NewHead = copyRandomList(head);
		printLinkedList(NewHead);
	}
	
	
	// ============================================================
    // FUNCTION: Copy Linked List With Random Pointer
    // ============================================================

    public static ListNode copyRandomList(ListNode head) {

        if (head == null) {
            return null;
        }

        // ========================================================
        // STEP 1:
        // Insert copied node in-between original nodes
        // ========================================================

        ListNode temp = head;

        while (temp != null) {

            // Create copy node
            ListNode copyNode = new ListNode(temp.data);

            // Copy node points to original next node
            copyNode.next = temp.next;

            // Original node points to copy node
            temp.next = copyNode;

            // Move to next ORIGINAL node
            temp = copyNode.next;
        }


        // ========================================================
        // STEP 2:
        // Connect random pointers of copied nodes
        // ========================================================

        temp = head;

        while (temp != null) {

            // Copy node is immediately after original node
            ListNode copyNode = temp.next;

            // If original random exists,
            // copy random should point to copied random node
            if (temp.random != null) {
                copyNode.random = temp.random.next;
            }

            // Move to next ORIGINAL node
            temp = copyNode.next;
        }


        // ========================================================
        // STEP 3:
        // Separate Original List and Copied List
        // ========================================================

        temp = head;

        // First copied node
        ListNode copyHead = head.next;

        // We use this pointer to build copied list
        ListNode copyTemp = copyHead;

        while (temp != null) {

            // Restore original list
            temp.next = temp.next.next;

            // Connect copied node to next copied node
            if (copyTemp.next != null) {
                copyTemp.next = copyTemp.next.next;
            }

            // Move both pointers
            temp = temp.next;
            copyTemp = copyTemp.next;

        }

        // Return head of copied Linked List
        return copyHead;
    }
	
	public static void printLinkedList(ListNode head) {
		ListNode temp = head;
		
		while(temp != null) {
			System.out.print("Present Node --> "+ temp.data);
			
			if(temp.next == null) System.out.print(" AND Next Node --> Null");
				
			if(temp.next != null) System.out.print(" AND Next Node --> "+temp.next.data);
			System.out.print(" AND Random Node --> "+temp.random.data);
			
			
			temp = temp.next;
			
			System.out.println();
		}
		
		System.out.println("--> null");
		/// ============================================================================================ ///
	    
		
		
	}
	
	
}

class ListNode {
	int data;
	ListNode next;
	ListNode random;
	
	
	public ListNode(int data) {
		this.data = data;
		this.next = null;
		this.random = null;
	}
	
}

package dsa_codingg.linkedlist;

public class RotateLinkedList {
		
	public static void main(String[] args) {
		int arr[] = {1,2,3,4,5};
		
		Node head = convertArrayToLinkedList(arr);
		printLinkedList(head);
		int k = 2;
		head = rotateLinkedListByk(head, k);
		printLinkedList(head);
	}
	
	public static Node rotateLinkedListByk(Node head, int k) {
		
		if (head == null || head.next == null) {
	        return head;
	    }
		
		int len = 1;
		Node tail = head;
		while(tail.next != null) {
			len++;
			tail = tail.next;
		}
		
		if(k % len == 0) return head;
		
		k = k % len;
		tail.next = head;
		Node newLastNode = findNthNode(head, len-k);
		head = newLastNode.next;
		newLastNode.next = null;
		return head;
	}
	// 1 2 3 4 5    k = 3;
	public static Node findNthNode(Node temp, int k) {
		int cnt = 1;
		while(temp != null) {
			
			if(cnt == k) return temp;
			
			cnt++;
			temp = temp.next;
		}
		return temp; 
	}
	
	public static Node convertArrayToLinkedList(int arr[]) {
		Node head = new Node(arr[0]);
		Node temp =head;
		for(int i=1; i<arr.length; i++) {
			Node newNode = new Node(arr[i]);
			
			temp.next = newNode;
			temp = newNode;
		}
		
		return head;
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

















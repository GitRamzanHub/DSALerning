package dsa_codingg.doublylinkedlist;

import java.util.HashMap;

public class LRUCache {
	private int capacity;
	private HashMap<Integer, Node> map;
	private Node head;
	private Node tail;
	
	public LRUCache(int capacity) {
		this.capacity = capacity;
		
		map = new HashMap(); // we will need actual hashmap
		
		head = new Node(0, 0);
		tail = new Node(0, 0);
		
		head.next = tail;
		tail.prev = head;
		
	}
	
	// helper function to remove node
	private void removeNode(Node node) {
		node.prev.next = node.next;
		node.next.prev = node.prev;
	}
	
	// helper function to add node at head;
	private void insertAfterHead(Node node) {
		node.next = head.next;
		node.prev = head;
		
		head.next.prev = node;
		head.next = node;
	}
	
	public int get(int key) {
		
		Node node = map.get(key);
		
		if(node == null) {
			return -1;
		}
		
		removeNode(node);
		
		insertAfterHead(node);
		
		return node.value;	
	}
	
	// function to put in LRU Chache if key is already present
	public void put(int key, int value) {
		
		if(!map.containsKey(key)) {
			// key doesn't exit check for cache is full?
			if(map.size() >= capacity) {
				// cache is full here...
				
				// remove LRU
				Node lru = tail.prev; // due to tail.prev contains the lru node
				
				// remove lru from dll
				removeNode(lru);
				
				// remove lru from hashmap
				map.remove(lru.key);				
				
			}
			// create new node
			Node newNode = new Node(key, value);
			// add to hashmap
			map.put(key, newNode);
			// add to MRU at DLL
			insertAfterHead(newNode);
		}else {
		
			// if key is present write here...
			
			// take the node
			Node node = map.get(key);
			// update the value of key
			node.value = value;
			// remove from the current position
			removeNode(node);
			// insert after head
			insertAfterHead(node);
		}
		
		
				
	}
	
	public static void main(String[] args) {
		LRUCache cache = new LRUCache(3);
		
		cache.put(1, 100);
		cache.put(2, 200);
		cache.put(3, 300);
		
		System.out.println(cache.get(1));
		
		cache.put(4, 400);
		
		System.out.println(cache.get(2));
		System.out.println(cache.get(3));
		System.out.println(cache.get(4));
	}
}

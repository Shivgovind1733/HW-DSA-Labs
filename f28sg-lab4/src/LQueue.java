/*
 * Queue implementation with a linked list.
 */
public class LQueue {
	
	private class Node{
		Object element;
		Node next;
		
		public Node(Object e, Node n){
			element = e;
			next = n;
		}
		
		public Node(Object e){
			element = e;
			next = null;
		}
	}
	
	private Node head;
	private Node tail;
	private int size;
	
	public LQueue(){
		head = null;
		tail = null;	
		size = 0;
	}
	
	/*
	 * Part 3: complete the following methods
	 */
	
	// Part 3: complete	
	/**
	 * Returns true if the queue is empty, false otherwise.
	 * 
	 * Where N is the number of elements in the queue the complexity is:
	 *
	 * O(1)
	 * 
	 * Because: There is no traversal required for this method since we only
	 * compare the size variable to 0. if Size is 0, we know the list is empty
	 */
	public boolean isEmpty(){
		return size == 0;
	}
	
	// Part 3: complete
	/**
	 * Returns how many elements are in the queue.
	 * 
	 * Where N is the number of elements in the queue the complexity is:
	 *
	 * O(1)
	 * 
	 * Because: Once again, no traversal is needed, we just return the size.
	 */
	public int size(){
		return size;
	}
	
	// Part 3: complete
	/**
	 * Adds a new element to the end of the queue.
	 * 
	 * Where N is the number of elements in the queue the complexity is:
	 *
	 * O(1)
	 * 
	 * Because: The last node can we accessed directly using the pointer for tail
	 * therefore, when we add new nodes, the size of N does not matter.
	 * we updating process for the pointer is fixed.
	 */
	public void enqueue(Object o) {
		
		Node newNode = new Node(o);
		
		if (tail == null) {
			// if a queue is empty, the new node will be both head and tail
			head = newNode;
		} else {
			
			// if the queue is not empty, the previous node to link to the new node.
			
			tail.next = newNode;
		}

		tail = newNode;
		size = size + 1;
	}
	
	// Part 3: complete	
	/**
	 * Removes the element at the front of the queue.
	 * 
	 * Where N is the number of elements in the queue the complexity is:
	 *
	 * O(1)
	 * 
	 * Because: Like to enqueue method, the pointer update has a fixed number.
	 * the size of N does not matter.
	 */
	public Object dequeue() throws QueueException{
		if (isEmpty()) 
			throw new QueueException("Empty Queue Detected!");
		
		// using head.element, we access the value inside the node.
		// an object frontVal is used to store this value.
		// we store this value since we have to the original value
		// if we do not store it, the value will change when we return it,
		// after modifying the head pointer.
		Object frontVal = head.element;
		
		// Since the value is stored, we can now move head pointer.
		head = head.next;
		
		
		// check if the queue is empty. 
		// if it is, head would be null, so we have to ensure tail
		// is null too.
		if (head == null)
			tail = null;
		size = size - 1;
		
		return frontVal;
		
	}
	
	// Part 3: complete
	/**
	 * Returns the element at the front of the queue without removing it.
	 * 
	 * Where N is the number of elements in the queue the complexity is:
	 *
	 * O(1)
	 * 
	 * Because: We just return the element at the front, we do not need to traverse
	 */
	public Object front() throws QueueException{
		if (isEmpty())
			throw new QueueException("Empty Queue Detected!");
		
		return head.element;
	}
	
}

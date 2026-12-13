class StackException extends RuntimeException{    
		public StackException(String err) {
			super(err);
		}
}

public class Stack implements StackADT {
	
	private class Node{
		int element;
		Node next;
		
		public Node(int e, Node n){
			element = e;
			next = n;
		}
		
		public int getValue() {
			return element;
		}
		
		public Node getNext() {
			return next;
		}
	}
	
	// this is a reference to the head node of the linked list
	private Node top;
	
	// keep track of the number of elements in the stack
	private int size;
	
	public Stack(){
		top = null;
		size = 0;
	}
	
	public boolean isEmpty(){
		return top == null;
	}
	
	public int size(){
		return size; 
	}
	
	// part 3: complete
	/** Adds a new element to the stack
	 * 
	 * Where N is the number of elements in the stack the complexity is:
	 *
	 * O(1)
	 * 
	 * Because: We are only creating a new node and changing the references to the top.
	 * The number of nodes in the stack does not matter.
	 * 
	 * @param o the integer to add to the top of the stack
	 */
	public void push(int o){
		// when a new node is added, the node should store o (the parameter of the function.
		// The new node should also point at the current top.
		
		top = new Node (o, top);
		size++;

	}
	
	// part 3: complete
	/** Removes an element from the top of the stack
	 * 
	 * Where N is the number of elements in the stack the complexity is:
	 *
	 * O(1)
	 * 
	 * Because: We are just finding the top node and changing the reference to top,
	 * by a single node. Once again, the size of the stack does not matter,
	 * we do not need to traverse, therefore it takes constant time.
	 *
	 * @return the integer that was at the top of the stack
	 * @throws StackException if the stack is empty
	 */
	public int pop() throws StackException{
		
		// If the stack is empty, we have nothing to pop.
		if (isEmpty()) {
			throw new StackException("Stack is empty. Cannot pop.");
		}
		// the top value has to be stored since we do not want to lose access to it.
		int stVal = top.getValue();
		// we shift the top from the current to the next value, making that the top
		top = top.getNext();
		
		size--;
		return stVal;
	}
	
	// part 3: complete
	/** Returns the integer at the top of the stack
	 * 
	 * Where N is the number of elements in the stack the complexity is:
	 *
	 * O(1)
	 * 
	 * Because: Only the value of the top node is returned. 
	 * We do not need to traverse the whole stack.
	 * 
	 * @return the integer at the top of the stack
	 * @throws StackException is the stack is empty
	 */
	public int top() throws StackException{
		// Similar to previous code. However, we only need to check
		// If it is empty, and if not, get the top value.
		if (isEmpty()) {
			throw new StackException("Stack is empty. Cannot find top.");
		}
		
		return top.getValue();
		
	}
	
	
	

}

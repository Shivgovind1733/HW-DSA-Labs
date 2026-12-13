class LinkedListException extends RuntimeException{    
	public LinkedListException(String err) {
		super(err);
	}
}


public class LinkedList {

	private class Node {
		private int value;
		private Node nextNode;

		public Node(int i) {
			value = i;
			nextNode = null; 
		}

		// returns the value stored in the node
		public int getValue() {
			return value;
		}

		// sets the value stored in the node
		public void setValue(int i) {
			value = i;
		}

		// Returns the Node that this Node links to
		// Note this may return null
		public Node getNextNode() {
			return nextNode;
		}

		// Sets the NextNode to the given Node
		public void setNextNode(Node n) {
			nextNode = n;
		}

		// adds Node n to the tail of the list
		public void addNodeAtTail(Node n) {
			if (this.nextNode == null) {
				this.nextNode = n;
			} else {
				this.nextNode.addNodeAtTail(n);
			}
		}

		public Node removeAtTail(Node valueAtTail) {
			if (this.nextNode == null) { // if this is the last node
				valueAtTail.setValue(this.getValue()); // copy out the value
				return null; // return null
			} else { // move onto the next Node
				this.nextNode = this.nextNode.removeAtTail(valueAtTail);
				return this;
			}

		}
	} // End of Node Class implementation

	private Node headNode; // Holds a reference to the head of the list

	public LinkedList() {
		headNode = null;
	}

	public void addAtHead(int i) {
		Node newNode = new Node(i); 
		newNode.setNextNode(headNode); 
		headNode = newNode; 
	}

	public void addAtTail(int i) {
		Node newNode = new Node(i);
		if (headNode == null) { 
			headNode = newNode;
		} else {
			headNode.addNodeAtTail(newNode);
		}
	}

	/*
	 * removes and returns the value at the head of the list
	 */ 
	public int removeAtHead() throws LinkedListException {
		if (headNode == null) {
			throw new LinkedListException("Cannot remove from the head of an empty linked list");
		} else {
			Node returnedNode = headNode;
			headNode = headNode.getNextNode();
			return returnedNode.getValue();
		}
	}

	/*
	 * See https://web.microsoftstream.com/video/5a15e714-bf98-4bf6-9124-573638723795
	 */
	public int removeAtTail() throws LinkedListException {
		if (headNode == null) {
			throw new LinkedListException("Cannot remove from the tail of an empty linked list");
		} else {
			Node returnedNode = new Node(-1);
			headNode = headNode.removeAtTail(returnedNode);
			return returnedNode.getValue();
		}
	}

	/*
	 * PART 2: complete the following methods
	 */

	/** The number of nodes in the linked list, and 0 for an empty linked list.
	 * 
	 * TODO Where N is the length of linked list the complexity is:
	 *
	 * O(N)
	 * 
	 * Because: Node now visits each node of the list only once,
	 * the only work being done is constant. 
	 * At each node that now visits, the visited variable is incremented 
	 * and the we move to the next node.
	 * 
	 * @return the number of nodes in the linked list
	 */
	public int size(){
		
		// a variable used to store how many nodes have been traversed through.
		int visited = 0; 
		
		// a variable to traverse through the list
		// We cannot use the head node itself to traverse the list
		// Because head node stores the start of the list.
		Node now = headNode;
		
		while(now != null){
			visited++; // Increments the number of nodes visited during traversal
			now = now.getNextNode(); // Traverse to the next node
		}
		return visited;
	}
	
	
	/** The sum of all integer nodes in the linked list, and 0 for an empty linked list.
	 *
	 * TODO Where N is the length of linked list the complexity is:
	 *
	 * O(N)
	 * 
	 * Because: As the previous method, the complexity is the same.
	 * Since each node is visited once and the similar operations are done.
	 * In total() method, once a node is visited, it is added to the sum,
	 * and we move to the next node.
	 * 
	 * @return the sum of all nodes in the linked list
	 */
	public int total(){ 
		
		int sum = 0;
		
		Node now = headNode; // to traverse through the list
		
		while (now != null) {
			sum = sum + now.getValue(); // we get the value stored in the node
			// and add it. Initially sum = 0. 
			// If the first node visited had a 5 stored, sum = 0 + 5 = 5
			
			now = now.getNextNode();
		}
		
		return sum;
	}

	/*
	 * Optional: reverse the linked lists so that the first element becomes
	 * the last, the second becomes the second last, and so on.
	 */
	public void reverse(){
			
	}

}

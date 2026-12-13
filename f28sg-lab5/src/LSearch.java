public class LSearch {


	private class Node {
		private Entry value;
		private Node nextNode;

		public Node(Entry v) {
			value = v;
			nextNode = null;
		}

		public Entry getValue() {
			return value;
		}

		public Node getNextNode() {
			return nextNode;
		}

		// Sets the NextNode to the given Node
		public void setNextNode(Node n) {
			nextNode = n;
		}
	}

	// Holds a reference to the head of the list
	private Node headNode;

	public LSearch() {
		headNode = null;
	}

	public void addAtHead(Entry e) {
		Node newNode = new Node(e); 
		newNode.setNextNode(headNode); 
		headNode = newNode; 
	}
	
	/*
	 * Part 3: complete
	 */	
	/**
	 * Uses linear search to look up a given name in the catalogue and returns the
	 * number if the name is in the catalogue. Otherwise it returns -1.
	 * 
	 * Where N is the number of entries in the catalogue the (worst case) complexity is:
	 *
	 * O(N)
	 * 
	 * Because: Similar to Linear search over an array, we traverse from the head of the list
	 * to the tail and compare with element(name) to be found. if name is at tail or not 
	 * available, execution time is high. Execution time is proportional to size of list in
	 * worst cases.
	 *  
	 * @param name is the person name to look for in the catalogue
	 * @return the number of that person, otherwise -1 to indicate an error
	 */
	public int linearSearch(String name){
		/* Planning notes:
		 * 
		 * we start at the head of the linked list to traverse down.
		 * we need a pointer to traverse, call it current.
		 * Current indicates where we are in the list.
		 * at each node, we need to get the value stored, get the name, and then compare it
		 * with the parameter of the function (name to be found). 
		 * Current pointer moved to next node
		 */
		
		Node current = headNode;
		while (current != null) {
			if (current.getValue().getName().equals(name)) {
				return current.getValue().getNumber();
			}
			current = current.getNextNode();
		}
		return -1; 
	}
}

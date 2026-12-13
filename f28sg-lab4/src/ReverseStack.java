public class ReverseStack {


	/*
	 * 1: complete implementation
	 */
	/** Reverses the order of elements in the given stack
	 * 
	 * Where N is the number of elements in the stack the complexity is:
	 *
	 * O(N)
	 * 
	 * Because: The operations that happen are:
	 * 1. Pop
	 * 2. Enqueue
	 * 3. Dequeue
	 * 4. Push
	 * All these operations take place for each elements once in constant time
	 * 
	 * @param st the stack to be reversed
	 */
	public static <T> void reverseStack(Stack<T> st){
		Queue<T> q = new Queue<T>(st.size()+1);
		// from the diagram given in lab document, we can tell
		// the top of the stack st will be head of the queue.
		// Since queue follows FIFO, the first element (head) will be removed first
		// and at the bottom of reversed stack.
		
		
		// we need to check if st is empty before we can add to queue.
		while (!st.isEmpty()) {
			q.enqueue(st.pop());
		}
		// After all elements of st is moved to q, we need to dequeue from q.
		// To end dequeue process, we need a while loop like earlier.
		// Checking is q is empty and to stop once q is empty.
		
		while (!q.isEmpty()) {
			st.push(q.dequeue());
		}
		
	}
	
	
	
	
}

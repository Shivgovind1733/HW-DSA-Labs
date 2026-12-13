
public class Sort {

	/*
	 * Part 4: complete method
	 */
	/**
	 * Sorts an array using a priority queue.
	 * 
	 * The effect of calling this method is that the input 'arr' array is
	 * updated in-place, rather than creating a new array holding the sorted value.
	 * 
	 * Where N is the number of elements in the array the complexity is:
	 *
	 * O(N log N) Linearithmic - operation count grows proportionally
	 * to input size n by log n.
	 * 
	 * Because: Inserting one element from array to pq = O(log N)
	 * Removing from pq = O(log N)
	 * When we have N number of elements being inserted and removed
	 * therefore, we have N(O log N + O log N) = 2N(log N) => O (N log N)
	 * 
	 * @param arr the array to be sorted in-place
	 */
	public static void sort(int[] arr){	
		// we need to create a pq that has a size large enough
		// to hold the size of the arr.
		PriorityQueue pq = new PriorityQueue(arr.length);
		
		// we have to loop through the array, and insert arr[i]
		// into pq
		for (int i = 0; i < arr.length; i++) {
			pq.insert(arr[i]);
		}
		
		// once all values are inserted into pq, removing values
		// will give the elements in sorted order
		
		// now we loop through and remove elements from pq.
		for (int i = 0; i < arr.length; i++) {
			arr[i] = pq.removeMin();
		}
	}
	// if we wanted descending order:
	
	// for (int i = arr.length - 1; i >= 0; i--) {
   //		 arr[i] = pq.removeMin();
}
	
	public static void main(String[] args){
		int[] arr = {53,3,5,2,4,67};
		Sort.sort(arr);
		// should be printed in order
		System.out.println(arr[0]);
		System.out.println(arr[1]);	
		System.out.println(arr[2]);
		System.out.println(arr[3]);	
		System.out.println(arr[4]);	
		System.out.println(arr[5]);	
	}
	
}

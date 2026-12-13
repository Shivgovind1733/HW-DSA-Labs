import java.util.ArrayList;
import java.util.Iterator;

public class ArraySort {

	/** Insertion sort of an array
	 * @param arr the array to be sorted in-place
	 */
	public static void insertionSort(int[] arr) {
		for (int i = 1; i < arr.length; i++) {
			int cur = arr[i];
			int j = i - 1;
			while (j >= 0 && arr[j] > cur) {
				arr[j + 1] = arr[j--];
				arr[j + 1] = cur;
			}
		}
	}

	/** Bubble sort of an array
	 * 
	 * This is Question 4
	 * 
	 * Where N is the number of elements in the array 'arr' the complexity is:
	 *
	 * O(N^2)
	 * 
	 * Because: The outermost while loop runs about N times, and for each while loop run,
	 * the for loop runs for about N elements
	 * 
	 * @param arr the array to be sorted in-place
	 * 
	 */
	public static void bubbleSort(int[] arr) {
		
		// we need to assume true so that at least one loop is ensured.
		boolean swaps = true;
		
		while (swaps == true) {
			// swaps not needed
			swaps = false;
			
			for (int i = 0; i<arr.length - 1; i++) {
				if (arr[i+1] < arr[i]) {
					
					// use a variable to store and swap.
					int stoTemp = arr[i];
					arr[i] = arr[i+1];
					arr[i+1] = stoTemp;
					
					swaps = true;
				}
				
			}
		}
	}

	/** Quick sort of an array. This method creates a new array with
	 * its values sorted, based on the values in the unsorted input array S.
	 * 
	 * This is Question 6
	 * 
	 * Where N is the number of elements in the array 'S' the complexity is:
	 *
	 * O(N^2)
	 * 
	 * Because: O(N^2) is the worst case scenario because, if the pivot value we choose
	 * is the largest or smallest number in the list, there will be N levels. Therefore O(N^2).
	 * 
	 *  However, on average, the complexity is N log N. Since each call, we break the list 
	 *  down into smaller lists. If we assume that the breaking down process is even, We will
	 *  have N amount of work in each level with log N levels each.
	 *  Therefore, N x log N = N log N.
	 *  
	 * 
	 * @param S the unsorted input array
	 * @return the sorted output array
	 */
	public static ArrayList<Integer> quickSort(ArrayList<Integer> S) {
		
		if (S.size() <= 1) {
			return S;
		}
		
		// The first element of S = pivot 
		int pivot = S.get(0);
		
		// less than (L), equal (E), greater(G) compared to pivot
		ArrayList<Integer> L = new ArrayList<Integer>();
		ArrayList<Integer> E = new ArrayList<Integer>();
		ArrayList<Integer> G = new ArrayList<Integer>();
		
		// a loop that runs until S is empty
		
		while(S.isEmpty() == false) {
			
			// Remove first element in S
			int item = S.remove(0);
			
			// moving item into the appropriate list
			if (item < pivot) {
				L.add(item);
			} else if (item == pivot) {
				E.add(item);
			} else {
				G.add(item);
			}
		}
		
		// After the while loop, recursively perform quick 
		//sort on L and G and assign those sorted lists into
		//new ArrayLists called sortedL and sortedG.
		
		ArrayList<Integer> sortedL = quickSort(L);
		ArrayList<Integer> sortedG = quickSort(G);
		
		
		// New list - combine all 3 sorted lists
		
		ArrayList<Integer> combinedArrL = new ArrayList<Integer>();
		combinedArrL.addAll(sortedL);
		combinedArrL.addAll(E);
		combinedArrL.addAll(sortedG);
		

		return combinedArrL;
	}

	
	/** predicate to check if array is sorted
	 * @param arr the array to be checked
	 * @return true if the array is sorted, false otherwise
	 */
	public static boolean isSorted(int[] arr) {
		for (int i = 0; i < arr.length - 1; i++)
			if (arr[i] > arr[i + 1])
				return false;
		return true;
	}

	
	/** predicate to check if arrayList is sorted.
	 *  Useful for checking ArrayList<Integer> lists returned
	 *  from Quick Sort.
	 * 
	 * @param arr the array to be checked
	 * @return true is the array is sorted, false otherwise
	 */
	public static boolean isSorted(ArrayList<Integer> arr) {
		Iterator i = arr.iterator();
		int val;
		if (i.hasNext())
			val = (int) i.next();
		else
			return true;
		while (i.hasNext()) {
			int nv = (int) i.next();
			if (val > nv)
				return false;
			val = nv;
		}
		return true;
	}

	
	/** Helper printing methods for testing
	 * @param arr the array to print
	 */
	private static void printIntArray(int[] arr) {
		System.out.print("[ ");
		for (Integer i : arr) {
			System.out.print(i + " ");
		}
		System.out.println(" ]");
	}

	private static void printIntArrayList(ArrayList<Integer> arr) {
		System.out.print("[ ");
		for (Integer i : arr) {
			System.out.print(i + " ");
		}
		System.out.println(" ]");
	}

	public static void main(String[] args) {
		// testing part1
		int[] arr1 = { 5, 4, 3, 2, 1 };
		bubbleSort(arr1);
		printIntArray(arr1);

		// testing part2
		ArrayList<Integer> arr2 = new ArrayList<Integer>();
		arr2.add(3);
		arr2.add(1);
		arr2.add(6);
		arr2.add(5);
		ArrayList<Integer> arr2_sorted = quickSort(arr2);
		printIntArrayList(arr2_sorted);
		// {5,4,3,5,1};

	}

}

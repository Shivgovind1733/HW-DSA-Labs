
public class Reverse {

	// Part 2
	//
	// Where N is the length of array 'arr' the complexity is:
	//
	// O(N)
	//
	/* Because:
	 The first and last element in the array is exchanged positions
	 until we get to the center of the array.
	 Each position exchange takes very little time, therefore O(1).
	 Since we have to do N/2 swaps,  we get O(1) x N/2 = O(N/2).
	 We only need to focus on how quick it is, so we can ignore the constant 1/2.
	 Therefore giving us O(N).
	 */
	public static void reverse(String[] arr){
		if (arr == null || arr.length <=1) {
			return;
			// if the array does not exist or is empty, there is nothing to reverse.
		}
		
		
		// We need a start index (left) and end index (right)
		int left = 0;
		int right = arr.length - 1; // -1 to get the correct index of the last arr element.
		
		while (left < right) {
			String tempSto = arr[left];
			arr[left] = arr[right];
			arr[right] = tempSto;
			
			right--; // Decrementing end pointer
			
			left++; // Incrementing start pointer
			
			
		}
		

	}
	
}

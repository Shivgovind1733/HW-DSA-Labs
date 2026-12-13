public class ASearch {


	private Entry[] catalogue;
	private int current;
	
	/*
	 * Assume 10 entries
	 */
	public ASearch(){
		catalogue = new Entry[10];
		current = 0;
	}
	
	/*
	 * Ignores adding if full (should really be handled by exception...)
	 */
	public void addEntry(Entry e){
		if(current < 10){
			catalogue[current++] = e;
		}
	}
	
	/*
	 * Part 2: complete implementation
	 */
	/**
	 * Uses linear search to look up a given name in the catalogue and returns the
	 * number if the name is in the catalogue. Otherwise it returns -1.
	 * 
	 * Where N is the number of entries in the catalogue the (worst case) complexity is:
	 *
	 * O(N)
	 * 
	 * Because: We need to traverse through the catalogue to find the name. If the name
	 * not available in the catalogue or is at the end, that much time is required.
	 * In that same worst case scenario, the execution time would increase with the 
	 * size of the catalogue.
	 *  
	 * @param name is the person name to look for in the catalogue
	 * @return the number of that person, otherwise -1 to indicate an error
	 */
	
	public int linearSearch(String name){
		
		// REMEMBER note for prep
		
		// Error:
		
		/* My code: 
		 * for (int i = 0; i < catalogue.length; i++ ) {     <-- ERROR
		 * for (int i = 0; i < current; i++ ) {              <-- CORRECT
		 * 
		 * This produced an error because the given code has 10 array slots
		 * in the catalogue. However, we only have 7 entries.
		 * Which means the remaining slots are empty (null) as we assign
		 * nothing to them.
		 * 
		 * Therefore catalogue.length would call a .getName() on a slot 
		 * where we have not assigned anything, causing an error.
		 */
		for (int i = 0; i < current; i++ ) {
			
			if (catalogue[i].getName().equals(name)) {
				// use catalogue[i].getName().equals(name))
				// because we do not use == for strings.
				// Since variable name is a string, .equals() is right.
				return catalogue[i].getNumber();
			}
		}
		return -1;
			
	}

	/*
	 * Part 4: complete implementation
	 */
	/**
	 * Uses binary search to look up a given name in the catalogue and returns the
	 * number if the name is in the catalogue. Otherwise it returns -1.
	 * 
	 * Where N is the number of entries in the catalogue the (worst case) complexity is:
	 *
	 * O(log n)
	 * 
	 * Because: 
	 *  
	 * @param first the array index of the start of search space
	 * @param last the array index of the end of the search space
	 * @param name the person name being searched for
	 * @return the persons phone number if their name is found or -1 otherwise
	 */

	/*My own code in Python for reference:
	 *  low = 0
		high = len(a)-1

		while low <= high:
    		mid = (low + high) // 2
    		if a[mid] == key:
        		print('key is at element', mid + 1)
        		break
    		elif a[mid] < key:
        		low = mid + 1
    		else:
        		high = mid - 1
		else:
    		print('Not found')
    		
    		
    	IMPLEMENTATION MUST BE IN RECURSIVE.
    	Therefore, instead of updating low or high alone, 
    	we need to call the search function.
	 */
	private int binarySearch(int first,int last,String name){
		if (first > last) {
			return -1;
		}
		int mid = (first + last) / 2;
		int result = name.compareTo(catalogue[mid].getName());
		
		if (result == 0) { // Found it, return number
			return catalogue[mid].getNumber();
			
		} else if (result > 0) { // name will be after the mid, right half of the array.
			// here, we call the function again with updated low
			// low = first
			// new first is the mid point + 1
			return binarySearch(mid + 1, last, name);
		}
		else { // name will be before the mid point, left half of the array. 
			// new last is the mid - 1, first is unchanged.
			return binarySearch(first, mid-1, name);
		}
	}

	// helper method exposed to the programmer
	public int binarySearch(String name){
		return binarySearch(0,current-1,name);
	}
	
	
}

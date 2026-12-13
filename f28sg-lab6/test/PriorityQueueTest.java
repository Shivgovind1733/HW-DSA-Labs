import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class PriorityQueueTest {

	/*
	 * Part 3: complete
	 */
	
	PriorityQueue pq;
	
	@Before
	public void setup(){
		pq = new PriorityQueue(20);
	}
	
	@Test
	public void insertTestMin() {
		// insert a few numbers then test pq.min()
		
		pq.insert(8);
		pq.insert(4);
		pq.insert(11);
		pq.insert(5);
		pq.insert(2);
		pq.insert(15);
		pq.insert(3);
		// 2 is the expected value 
		assertEquals(2, pq.min());
	}
	
	@Test
	public void insertTestSize() {
		// insert a few numbers then test pq.size()
		pq.insert(8);
		pq.insert(4);
		pq.insert(11);
		pq.insert(5);
		pq.insert(2);
		pq.insert(15);
		pq.insert(3);
		// 7 values, so expected is 7 elements
		assertEquals(7, pq.size());
	}

	@Test
	public void removeMinTest() {
		// step 1: add a few numbers to pq
		pq.insert(8);
		pq.insert(4);
		pq.insert(11);
		pq.insert(5);
		pq.insert(2);
		pq.insert(15);
		pq.insert(3);
		
		// step 2: call pq.removeMin() a few times to check
		//         numbers are returned in ascending order 
		
		assertEquals(2, pq.removeMin());
		assertEquals(3, pq.removeMin());
		assertEquals(4, pq.removeMin());
		assertEquals(5, pq.removeMin());
		assertEquals(8, pq.removeMin());
		assertEquals(11, pq.removeMin());
		assertEquals(15, pq.removeMin());
	}
	
	
	@Test(expected=PriorityQueueException.class)
	public void removeMinEmptyTest() {
		pq.removeMin();
	}
}	

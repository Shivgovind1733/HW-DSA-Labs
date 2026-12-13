import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class LQueueTest {

	LQueue q;
	@Before
	public void setup()
	{
		q = new LQueue();
	}
	
	/*
	 * 2: complete the following test methods as specified. 
	 */
	
	@Test
	public void testIsEmpty() {
		assertTrue(q.isEmpty());
	}
	
	@Test
	public void testIsEmptyFalse() {
		q.enqueue("X");
		assertFalse(q.isEmpty());
	}

	@Test
	public void testSizeEmpty() {
		// test the size of an empty queue is 0
		assertEquals(0, q.size());
	}
	
	@Test
	public void testSizeNonEmpty() {
		// add an element(s) to the queue
		q.enqueue("X");
		q.enqueue("Y");

		// then test the size of the queue
		assertEquals(2, q.size());
		
		// checking again by removing an element
		q.dequeue();
		assertEquals(1, q.size());
	}

	@Test
	public void testEnqueue() {
		// enqueue an element(s) to the queue
		q.enqueue("X");
		assertEquals("X", q.front());
		
		// then test that the correct element is at the front
		q.enqueue("Y");
		q.enqueue("Z");
		q.enqueue("A");
		assertEquals("X", q.front());
	}
	
	@Test
	public void testDequeue() {
		// enqueue multiple elements to the queue
		q.enqueue("A");
		q.enqueue("B");
		q.enqueue("C");
		q.enqueue("X");
		q.enqueue("Y");
		// then check that they are returned in the
		// correct order with dequeue.
		
		assertEquals("A", q.dequeue());
		assertEquals("B", q.dequeue());
		assertEquals("C", q.dequeue());
		assertEquals("X", q.dequeue());
		assertEquals("Y", q.dequeue());
		
		assertTrue(q.isEmpty());
	}
	
	@Test(expected = QueueException.class)  
	public void testEmptyDequeue() {  
		q.dequeue(); 
	}
	
	@Test(expected = QueueException.class)  
	public void testEmptyFront() {
		// try to get the front value of an empty queue
		q.front();
	}
}

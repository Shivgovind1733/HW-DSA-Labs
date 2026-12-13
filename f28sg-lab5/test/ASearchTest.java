import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class ASearchTest {

	ASearch as;
	/*
	 * Part 1: complete unit tests
	 */
	@Before
	public void setup(){
		as = new ASearch();
		as.addEntry(new Entry("Andrew",111));
		as.addEntry(new Entry("Ben", 543));
		as.addEntry(new Entry("Bob", 278));
		as.addEntry(new Entry("Brian", 419));;
		as.addEntry(new Entry("Ewen",321));
		as.addEntry(new Entry("Peter",123));
		as.addEntry(new Entry("Roger",222));
		
	}
	
	@Test
	public void testLinearSearchOK() {
		// test the linear search method for someone who's in the collection
		assertEquals(111, as.linearSearch("Andrew"));
		assertEquals(543, as.linearSearch("Ben"));
		assertEquals(278, as.linearSearch("Bob"));
		assertEquals(419, as.linearSearch("Brian"));
		assertEquals(321, as.linearSearch("Ewen"));
		assertEquals(123, as.linearSearch("Peter"));
		assertEquals(222, as.linearSearch("Roger"));
	}

	@Test
	public void testLinearSearchFail() {
		// test the linear search method for someone who's not in the collection
		assertEquals(-1, as.linearSearch("Shiv"));
	}
	
	@Test
	public void testBinarySearchOK() {
		// test the binary search method for someone who's in the collection
		assertEquals(111, as.binarySearch("Andrew"));
		assertEquals(543, as.binarySearch("Ben"));
		assertEquals(278, as.binarySearch("Bob"));
		assertEquals(419, as.binarySearch("Brian"));
	}
	
	@Test
	public void testBinarySearchFail() {
		// test the binary search method for someone who's not in the collection
		assertEquals(-1, as.binarySearch("Shiv"));
	}
	
	@Test
	public void testBinarySearchBen() {
		assertEquals(543,as.binarySearch("Ben"));
	}
	
	@Test
	public void testBinarySearchBob() {
		assertEquals(278,as.binarySearch("Bob"));
	}
	
	@Test
	public void testBinarySearchBrian() {
		assertEquals(419,as.binarySearch("Brian"));
	}

}

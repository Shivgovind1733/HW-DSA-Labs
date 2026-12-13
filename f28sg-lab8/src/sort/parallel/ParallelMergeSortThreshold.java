package sort.parallel;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

import sort.sequential.SequentialMergeSort;
import sort.sequential.SortingCommon;
import utils.Benchmark;

/*
 * Merge Sort results with thresholding
 * ~~~~~~~~~~~~~~~~~~
 *
 * After parallelisation:
 * 
 * - 1 thread
 *   - no threshold: runtime=3024ms	1 steals
 *   - threshold=128: runtime=3004ms	1 steals
 *   - threshold=512: runtime=3313ms	1 steals
 *   - threshold=2048: runtime=3060ms	1 steals
 *   - threshold=8192: runtime=3270ms	1 steals
 *
 * - 2 threads
 *   - no threshold: runtime=2322ms	2 steals
 *   - threshold=128: runtime=2355ms	2 steals
 *   - threshold=512: runtime=2167ms	2 steals
 *   - threshold=2048: runtime=2657ms	2 steals
 *   - threshold=8192: runtime=2172ms	2 steals
 *
 *   <insert more if you have more than 2 CPU cores>
 *   
mergeSort	 no threshold		4 threads	runtime=2025ms	4 steals
mergeSort	 threshold=128		4 threads	runtime=2012ms	4 steals
mergeSort	 threshold=512		4 threads	runtime=2090ms	4 steals
mergeSort	 threshold=2048		4 threads	runtime=1996ms	4 steals
mergeSort	 threshold=8192		4 threads	runtime=2358ms	4 steals


mergeSort	 no threshold		8 threads	runtime=2254ms	11 steals
mergeSort	 threshold=128		8 threads	runtime=1994ms	11 steals
mergeSort	 threshold=512		8 threads	runtime=2318ms	13 steals
mergeSort	 threshold=2048		8 threads	runtime=2125ms	14 steals
mergeSort	 threshold=8192		8 threads	runtime=2102ms	8 steals


mergeSort	 no threshold		16 threads	runtime=2554ms	36 steals
mergeSort	 threshold=128		16 threads	runtime=2245ms	19 steals
mergeSort	 threshold=512		16 threads	runtime=2083ms	29 steals
mergeSort	 threshold=2048		16 threads	runtime=1985ms	22 steals
mergeSort	 threshold=8192		16 threads	runtime=1925ms	8 steals

 *
 * Parameters of the shortest runtime:
 * - runtime: 1925ms
 * - how many threads: 16
 * - threshold value: 8192
 * 
 * Best parallel speedup:(3024/1925) = 1.5709
 * 
 * Parallelism efficiency:
 * 1.5709/16 = 0.0981
 * 0.0981 x 100 = 9.81%
 * ANS = 9.81%
*/

public class ParallelMergeSortThreshold extends RecursiveTask<LinkedList<Integer>> {
	LinkedList<Integer> arr;
	int threshold;

	public ParallelMergeSortThreshold(LinkedList<Integer> arr, int threshold) {
		this.arr = arr;
		this.threshold = threshold;
	}

	@Override
	protected LinkedList<Integer> compute() {
		int length = arr.size();

		// Q2: rewrite the base case condition and body of this if statement,
		// so that you run:
		//
		// sequential merge sort for small inputs (the "base case")
		// by using SequentialMergeSort.mergeSort(..) 
		//
		// or run
		//
		// parallel merge sort in parallel for large inputs (the "recursive" case)
		if (length < threshold) {
			// sequential
			return SequentialMergeSort.mergeSort(arr);
		}

		else { // parallel case

			/* compute the size of the two sub arrays */
			int halfSize = length / 2;

			/* declare these as `left` and `right` arrays */
			LinkedList<Integer> left = new LinkedList<Integer>();
			LinkedList<Integer> right = new LinkedList<Integer>();

			/* populate the left array with values */
			Iterator<Integer> it = arr.iterator();
			int index = 0;
			while (index < halfSize) {
				left.add(it.next());
				index++;
			}

			/* populate the right array with values */
			index = 0;
			while (index < length - halfSize) {
				right.add(it.next());
				index++;
			}
			
			// replace this to use the parallel fork/join approach but this
			// time using this ParallelMergeSoftThreshold class to create the two tasks,
			// rather than the ParallelMergeSort class that you used in Q1B. Remember
			// that this time you also need to pass the threshold as the 2nd argument
			// to the constructor.
			
			// LinkedList<Integer> resultLeft = SequentialMergeSort.mergeSort(left);
			// LinkedList<Integer> resultRight = SequentialMergeSort.mergeSort(right);

			ParallelMergeSortThreshold leftTask = new ParallelMergeSortThreshold(left, threshold);
			ParallelMergeSortThreshold rightTask = new ParallelMergeSortThreshold(right, threshold);
			
			leftTask.fork();
			LinkedList<Integer> resultRight = rightTask.compute();
			LinkedList<Integer> resultLeft = leftTask.join();
			
			/* merge the sorted sub arrays */
			return SequentialMergeSort.merge(resultLeft, resultRight);
		}
	}

	/**
	 * Threshold based parallel merge sort
	 * 
	 * @param numbers     the input list
	 * @param threshold   when to switch from parallel divide-and-conquer to
	 *                    sequential divide-and-conquer
	 * @param parallelism how many threads to use in the ForkJoin workpool
	 * @return the sorted list
	 */
	public static LinkedList<Integer> parallelMergeSortThreshold(LinkedList<Integer> numbers, int threshold,
			int parallelism) {
		ForkJoinPool pool = new ForkJoinPool(parallelism);
		ParallelMergeSortThreshold mergeSortTask = new ParallelMergeSortThreshold(numbers, threshold);
		LinkedList<Integer> result = pool.invoke(mergeSortTask);
		return result;
	}

	/**
	 * Benchmarks threshold based parallel merge sort
	 */
	public static void main(String[] args) {
		/* generates a random list */
		LinkedList<Integer> numbers = SortingCommon.randomList(50000);

		/* gets the number of cores in this computer's CPU */
		int cpuCores = Runtime.getRuntime().availableProcessors();

		/*
		 * 1. prints the runtime for the parallel merge sort from Q1B.
		 * 
		 * 2. prints the runtime for the threshold based parallel merge sort for the
		 * implementation in Q2.
		 */
		for (int threads = 1; threads <= cpuCores; threads *= 2) {
			System.out.print("mergeSort\t no threshold\t\t");
			Benchmark.parallel(new ParallelMergeSort(numbers), threads);
			for (int threshold = 128; threshold <= 8192; threshold *= 4) {
				System.out.print("mergeSort\t threshold=" + threshold + "\t\t");
				Benchmark.parallel(new ParallelMergeSortThreshold(numbers, threshold), threads);
			}
		}
	}

}
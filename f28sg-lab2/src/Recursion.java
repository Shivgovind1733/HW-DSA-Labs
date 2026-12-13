public class Recursion {

	// Part 1: complete
	public static int sum(int n){
		// For recursion, we need a Base case and Recursive case
		if (n == 0) {
			return 0; // This would be the base case (condition to stop the function)
		}
		return n + sum(n-1); // Recursive case (invokes itself)
	}

	
	
	// Part 1 complete
	
	//  4*3 =12 (m=4 , n=3)
	// 4+4+4 = 12
	// m should be added n times. 
	public static int multiply(int m, int n){
		
		/*
		 * No using java * operator.
		* compute m*n using only
		Java’s addition operator + and negation operator - and recursion.
		 */
		if (n == 0) {
			return 0; // Any number multiplied by 0 = 0
		}
		if (n<0) {
			return -multiply(m,-n); 
			// the -multiply ensures that it fixes the sign of the answer since n is negative.
			// for example, if our parameters are m = 4, n = -3,
			// multiply(4, -3), would result -12
		}
		// The function takes in two parameters 
		// The logic here is as follows:
		// Lets consider 4*3
		// 4*3 = 4 + (4*2)
		return m + multiply(m, n-1); 
	}
	
	
	// Part 1: complete
	public static int Fibonacci(int n){
		// We have two base cases as Fibonacci 0 and 1 gives the same value.
		if (n <= 0) {
			return 0; // Fibonacci(0) = 0
		}
		if (n == 1) {
			return 1; // Fibonacci(1) = 1
		}
		// Lets consider Fibonacci(5)
		// The answer would be Fibonacci (4) + Fibonacci (3)
		return Fibonacci(n-1) + Fibonacci(n - 2);
	}


}
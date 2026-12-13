// exception used for Q5
class CalculateException extends RuntimeException{    
	public CalculateException(String err) {
		super(err);
	}
}

public class Calculator {

	/*
	 *  Methods for Part 3
	 */
	public static int calculate(String [] cmds){
		Stack pstack = new Stack(100); 
		// object pstack is the stack that holds numbers and results
		// and has a capacity of 100
		for (int i = cmds.length - 1; i>=0; i--) {
			String item = cmds[i];
			
			if (isNumber(item)) {
				pstack.push(convert(item));
			} 
			else {
				int left = (Integer) pstack.pop();
				int right = (Integer) pstack.pop();
				pstack.push(applyOp(left, item, right));
			}
		}
		return (Integer) pstack.pop();
	}	

	public static int convert(String s) throws NumberFormatException{
		return Integer.parseInt(s);
		
	}

	public static boolean isNumber(String s){
		try {
			convert(s);
			return true;
		} catch (NumberFormatException e) {
			return false;
		}
	}

	// apply the operator after converting the numbers
	public static int applyOp(int left,String op,int right){
		if (op.equals("+")) {
			return left+right;
		} else if (op.equals("-")) {
			return left-right;
		} else if (op.equals("*")) {
			return left*right;
		} else if (op.equals("/")) {
			if (right == 0) {
				throw new CalculateException("Division by Zero. Math Error");
			}
			return left/right;
		} else {
			throw new CalculateException("Unknown Operator Found: " + op);
		}
		
	}
}

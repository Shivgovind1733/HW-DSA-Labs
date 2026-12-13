import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.Rectangle2D;

public class RecursiveSquares extends Frame {

	public RecursiveSquares() {
		setSize(350, 300);
		addWindowListener(new WindowAdapter() {
			public void windowClosing(WindowEvent windowEvent) {
				System.out.println("close event");
				System.exit(0);
			}
		});
	}

	private void drawSquare(Graphics2D g, int xPosition, int yPosition, int length, int n) {
		 // parameter g is used to draw the squares and will not change between calls.
		 // length is length of the edge of the square
		 // n is the number of times recursion steps are left
		
		/* Check to see if the base case has been reached */
		if (n == 0) {
			return;
		}
		/* Otherwise, the recursive case
		 * 
		 * Step 1: draw the square with:
		 * 
		    g.draw(new Rectangle2D.Double(xPosition, yPosition, length, length));
		 *      
		 * Step 2: make recursive calls to draw 4 smaller squares next time.
		 * */
		
		// Step 1:
		 g.draw(new Rectangle2D.Double(xPosition, yPosition, length, length));
		 /*
		  * The original square coordinates:
		  * Upper-left corner = (100,100)
		  * Upper-right corner = (200,100) Since length is 100, xleft + 100 = 200 (new x)
		  * Bottom-left corner = (100,200) 
		  * Bottom-right corner = (200,200)
		  * Length of Edge: 100
		  */
		 
		 
		// Step 2:
		 /*
		  * lengthNew is the variable that represents the length of smaller squares.
		  * The edge length of the smaller squares should be half the size of the current square.
		  */
		 int lengthNew = length / 2;
		 int centerPoint = lengthNew / 2; // The smaller squares are centered
		 // on the previous square's corner.
		 // (lets consider n=2),
		 // should be the corner coordinates of the original square,
		 // n=1 square = (100,100), (200,100), (100,200), (200,200)
		 // The position of the square is its upper-left corner.
		 // Therefore, to center it perfectly, i need to move it to the left and then upwards by half of its own width.
		 
		 // Upper-Left Square
		  // xSpan = 75 -> 125, ySpan = 75 -> 125
		 drawSquare(g, xPosition - centerPoint, yPosition - centerPoint, lengthNew, n-1);
		 
		 // Bottom-Left Square
		// xSpan = 75 -> 125, ySpan = 175 -> 225
		 drawSquare(g, xPosition - centerPoint, yPosition + length - centerPoint, lengthNew, n-1);
		 
		 // Upper-Right Square
		// xSpan = 175 -> 225, ySpan = 75 -> 125
		 drawSquare(g, xPosition + length - centerPoint, yPosition - centerPoint, lengthNew, n-1);
		 
		 // Bottom-Right Square
		// xSpan = 175 -> 225, ySpan = 175 -> 225
		 drawSquare(g, xPosition + length - centerPoint, yPosition + length - centerPoint, lengthNew, n-1);
	}
	
	
	@Override
	public void paint(Graphics g) {
		Graphics2D g2 = (Graphics2D) g;
		// recursive pattern of order n
		int n = 4;
		drawSquare(g2, 100, 100, 100, n);
	}

	public static void main(String[] args) {
		RecursiveSquares squaresGUI = new RecursiveSquares();
		squaresGUI.setVisible(true);
	}
}

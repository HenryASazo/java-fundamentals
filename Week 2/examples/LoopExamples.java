package week_2;

public class LoopExamples {
	public static void main( String[] args) {
		
		// Example of a simple for loop
		for(int i = 0; i < 5; i++) {
			System.out.println("For-loop at value: " + i);
		}
		
		// Spacing
		System.out.println("\n\n");
		
		// Example of a Do-While loop
		boolean x = false;
		int counter = 0;
		do {
			if(counter > 10) {
				x = true;
			}
			System.out.println("Do-while at value: " + counter);
			counter++;
		}while(x != true);
		
		// Spacing
		System.out.println("\n\n");
		
		// Example of a while loop
		int y = 10;
		while(y > 0) {
			System.out.println("While at value: " + y);
			y--;
		}
	}

}

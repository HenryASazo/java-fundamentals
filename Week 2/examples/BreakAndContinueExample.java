package week_2;

public class BreakAndContinueExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Example of break being used 
		System.out.println("We are using break here!");
		for(int i = 0; i < 10; i++) {
			System.out.println(i);
				
			if( i == 6) {
				break;
			}
		}
				
		System.out.println("\n");
				
		// Example of continue being used
		System.out.println("We are using continue here!");
		for(int i = 0; i < 10; i++) {
			if( i == 6) {
				continue;
			}
			
			System.out.println(i);
		}
	}
}

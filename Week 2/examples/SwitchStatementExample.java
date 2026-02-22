package week_2;
import java.util.Scanner;

public class SwitchStatementExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

		// Prompt the user to enter a day of the week
		System.out.print("Enter a day of the week: ");
		String day = scanner.nextLine().trim();

		// Use a switch statement to output the corresponding number
		switch (day.toLowerCase()) 
		{
			case "monday":
				System.out.println("1");
		        break;
		    case "tuesday":
		        System.out.println("2");
		        break;
		    case "wednesday":
		        System.out.println("3");
		        break;
		    case "thursday":
		        System.out.println("4");
		        break;
		    case "friday":
		         System.out.println("5");
		         break;
		    case "saturday":
		         System.out.println("6");
		         break;
		    case "sunday":
		         System.out.println("7");
		         break;
		    default:
		         System.out.println("Invalid input.");
		         break;
		 }
		scanner.close();
	}

}

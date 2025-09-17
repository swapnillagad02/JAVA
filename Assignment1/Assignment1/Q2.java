import java.util.Scanner;

public class Q2{
		public static void main(String[] args) {
			    Scanner sc = new Scanner(System.in);

			    System.out.print("Enter first double value: ");
			    if (!sc.hasNextDouble()) {
			    	System.out.println("Error:not a double value.");
			    	return ;
			    }
			    double d1 = sc.nextDouble();

			    System.out.print("Enter second double value: ");
			    if (!sc.hasNextDouble()) {
			    	System.out.println("Error:not a double value.");
			    	return;
			    }
			    double d2 = sc.nextDouble();

			    double avg = (d1 + d2) / 2;
			    System.out.println("Average: " + avg);
		}
	
}

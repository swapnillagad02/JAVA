import java.util.Scanner;
class Test{
	Scanner sc = new Scanner(System.in);
		int menu() {
		System.out.println("MENU : ");
		System.out.println("----------------------------------");
		System.out.println("1. Dosa ");
		System.out.println("2. Samosa ");
		System.out.println("3. Idli");
		System.out.println("4. Kacchori");
		System.out.println("5. Pohe");
		System.out.println("6. Vada");
		System.out.println("7. Noodles");
		System.out.println("8. Kaju katli");
		System.out.println("9. Rasgulla");
		System.out.println("10.Generate Bill");
		System.out.println(" ");
		System.out.print("Enter your choice : ");
		int choice = sc.nextInt();
		
		return choice;	
	}		
}
public class Q3{
	public static void main(String[] args) {
		int choice;
		double bill = 0;
		Test obj = new Test();
		while((choice= obj.menu())!=0){
			switch(choice) {
			case 1:
				bill+=60;
				break;
			case 2:
				bill+=30;
				break;
			case 3:
				bill+=50;
				break;
			case 4:
				bill+=30;
				break;
			case 5:
				bill+=30;
				break;
			case 6:
				bill+=50;
				break;
			case 7:
				bill+=50;
				break;
			case 8:
				bill+=180;
				break;
			case 9:
				bill+=120;
				break;
			case 10:
				System.out.println("---------------------");
				System.out.println("Total Bill : "+bill);
				System.out.println("----------------------");
				System.out.println("To exit please press 0");
				System.out.println("-----------------------------");
				break;
			default:
				System.out.println("Please enter valid data");
				break;
				
			}
			
		}
	}
}

package day9homework;
import java.util.Scanner;

public class BookingApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		try {
		Scanner inp = new Scanner(System.in);
		System.out.println("Enter Ride Type(car or auto)");
		String Type = inp.nextLine();
		
		System.out.println("Enter the Distance");
		int dist = inp.nextInt();
		
		
		
		
		
		
		if(Type.equals("car")) {
			CarRide c = new CarRide();
			c.RideType();
			System.out.print(c.Fare(dist));
			
		}
		else if (Type.equals("auto")) {
			AutoRide a = new AutoRide();
			a.RideType();
			System.out.print(a.Fare(dist));
		}
		else {
			System.out.println("Invalid Input");
		}
		
		
		
	}
//		catch(Exception e) {
//			System.out.println("Something went wrong.");
//		}
//		}
	

}

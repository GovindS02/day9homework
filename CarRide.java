package day9homework;

public class CarRide extends Ride{
	 public int Fare(int dist) {
		 int bsrate= 20;
		 int Fares = dist*bsrate;
		 return Fares;
	 }
	 public void RideType() {
		 System.out.println("Car Ride");
	 }
}

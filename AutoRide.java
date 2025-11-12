package day9homework;

public class AutoRide extends Ride {
	public int Fare(int dist) {
		int bsrate =10;
		int Fares= dist*bsrate;
		return Fares;
		
	}
	public void RideType() {
		System.out.println("Auto Ride");
	}

}

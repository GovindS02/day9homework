package day9homework;

abstract class Ride {
	public void RideType(){
		System.out.println("Generic Ride");
	}
	abstract int Fare(int dist);
}

package Abstraction;

public class Program {
	public static void main(String []args) {
		Car c1  = new Honda();
		Car c2 = new Wagonr();
		Car c3 = new Innova();
		
		System.out.println("Sedan: "+c1.getIsSedan()+" , "+"Seats: "+c1.getSeats());
		System.out.println("Sedan: "+c2.getIsSedan()+" , "+"Seats: "+c2.getSeats());
		System.out.println("Sedan: "+c3.getIsSedan()+" , "+"Seats: "+c3.getSeats());
		
	}
}

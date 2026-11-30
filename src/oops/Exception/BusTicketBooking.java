package oops.Exception;

import java.util.Scanner;

class InvalidAgeException extends Exception{
	InvalidAgeException(String message){
		super(message);
	}
}
class InvalidAmountException extends Exception{
	InvalidAmountException(String message){
		super(message);
	}
}

public class BusTicketBooking {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	try {
		System.out.println("Enter Customer Age");
		int age=sc.nextInt();
		if(age<=0){
			throw new InvalidAgeException("Age Must be Grater Then Zero");
		}
		System.out.println("Age is Valid");
		System.out.println("Enter Ticket Amount");
		double amount=sc.nextDouble();
		if(amount<=0) {
			throw new InvalidAmountException("Invalid Ticket Amount");
		}
		System.out.println("Payment Sucessful");
		System.out.println("Ticket Booked Successfully");
	}catch(InvalidAgeException e) {
		System.out.println(e.getMessage());
	}catch(InvalidAmountException e) {
		System.out.println(e.getMessage());
	}finally {
		System.out.println("Thankyou for the Booking");
		sc.close();
	}

	}

}

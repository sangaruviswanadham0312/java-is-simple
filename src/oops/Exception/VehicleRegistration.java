package oops.Exception;

import java.util.Scanner;

class InvalidLicienceNumberException extends Exception{
	InvalidLicienceNumberException(String msg){
		super(msg);
	}
}
class InvalidAgeForRegistrationException extends Exception{
	InvalidAgeForRegistrationException(String msg){
		super(msg);
	}
}
class DrivingTestNotQualifiedException extends Exception{
	  DrivingTestNotQualifiedException(String msg){
		  super(msg);
	  }
}
class InsufficientAmountException extends Exception{
	InsufficientAmountException(String msg){
		super(msg);
	}
}

public class VehicleRegistration {

	public static void main(String[] args) throws InsufficientAmountException {
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Enter Customer Age:");
			int age=sc.nextInt();
			System.out.println("Enter Licience Number:");
			String number=sc.next();
			System.out.println("Are You Qualified in Driving Test(True/False)");
			boolean test=sc.nextBoolean();
			System.out.println("Enter Amount:");
			double amount=sc.nextDouble();
			if(age<18) {
				throw new InvalidAgeForRegistrationException("Age Must Be 18 or Above");
			}
			if(number.length()<8) {
				throw new InvalidLicienceNumberException("Licienece Number Must be Contain at Least 8 Characters  ");
			}
			if(amount<1500) {
				throw new InsufficientAmountException("Minimum Registration Amount is 1500");
			}if(!test) {
				throw new DrivingTestNotQualifiedException("You are Not Qualifies Driving Test");
			}
			System.out.println("Registration Sucessful");
		}catch(DrivingTestNotQualifiedException e) {
			System.out.println(e.getMessage());
		}catch(InvalidAgeForRegistrationException e) {
			System.out.println(e.getMessage());
		}catch(InvalidLicienceNumberException e) {
			System.out.println(e.getMessage());
		}catch(InsufficientAmountException e) {
			System.out.println(e.getMessage());
		}catch(Exception e) {
			System.out.println("Invalid Input Enter Correct Data");
		}
		sc.close();
	}

}

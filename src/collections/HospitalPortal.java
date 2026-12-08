package collections;

import java.util.Scanner;

class InvalidPatientIdException extends Exception{
	InvalidPatientIdException(String msg){
		super(msg);
	}
}
class InvalidReasonException extends Exception{
	InvalidReasonException(String msg){
		super(msg);
	}
}
class InvalidAmountException extends Exception{
	InvalidAmountException(String msg){
		super(msg);
	}
}

public class HospitalPortal {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			System.out.println("Enter Patient Id:");
			String id=sc.nextLine();
			System.out.println("Enter Reason for Sickness:");
			String reason=sc.nextLine();
			System.out.println("Enter Amount to Pay:");
			double amount=sc.nextDouble();
			if(id==null || id.trim().isEmpty()) {
				throw new InvalidPatientIdException("Patient Id Should Not Be Empty");
			}if(reason==null || reason.trim().isEmpty()) {
				throw new InvalidReasonException("Reason Should Not bE empty");
			}if(amount<=0) {
				throw new InvalidAmountException("Amount Sholud be Grater Than Zero");
			}
			System.out.println("-------------------------");
			System.out.println("      Patient Details    ");
			System.out.println("---------------------------");
			System.out.println("Patient Id:"+id);
			System.out.println("Reason:"+reason);
			System.out.println("Amount to Pay:"+amount);
		}catch(InvalidPatientIdException e){
			System.out.println(e.getMessage());
		}catch(InvalidReasonException e) {
			System.out.println(e.getMessage());
		}catch(InvalidAmountException e) {
			System.out.println(e.getMessage());
		}finally {
			sc.close();
		}

	}

}

package javaprogramming;
import java.util.Scanner;
public class IfElase {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Your User Name:");
		String username=sc.nextLine();
		System.out.println("Enter Your Password:");
		String password =sc.nextLine();
		if(username.equals("vishwa")&&password.equals("vishwa123")){
			System.out.println("Login Sucessful");
		}else {
			System.out.println("password and username miss match");
			System.out.println("Try Again Later");
		}
		System.out.println("Main method Ended");
	}

}

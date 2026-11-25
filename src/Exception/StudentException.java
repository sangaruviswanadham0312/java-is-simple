package Exception;

import java.util.Scanner;

public class StudentException {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		try {
			int totalMarks=0;
			int count=0;
			int avg=totalMarks/count;
			System.out.println("Average:"+avg);
		}catch(ArithmeticException e){
			System.out.println("Cannot divided by Zero");
		}
		try {
			int marks[]= {80,90,75};
			System.out.println(marks[5]);
		}catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Invalid Array Index");
		}
		try {
			String username="Chitti";
			System.out.println(username.charAt(10));
		}catch(StringIndexOutOfBoundsException e) {
			System.out.println("Invalid Char Position");
		}
		try {
			String name="null";
			System.out.println(name.length());
		}catch(NullPointerException e) {
			System.out.println("Student name is null");	
		}
		try {
			System.out.println("Enter Student Marks:");
			int studentmarks=sc.nextInt();
			System.out.println("Student Marks:"+studentmarks);
		}catch(java.util.InputMismatchException e) {
			System.out.println("Please Enter Integer Marks Only");
		}
        sc.close();
	}

}

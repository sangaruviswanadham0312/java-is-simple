package javaConditionalStatements;

import java.util.Scanner;

public class MultiplicationTable {

	public static void main(String[] args) {
		System.out.println("Tables");
		String yn="";
		do {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int n=sc.nextInt();
		for(int i=1;i<=10;i++) {
			System.out.println(n+"X"+i+"="+(n*i));
		}
		System.out.println("If you want comtinue Y/N");
		yn=sc.next();
		}while(yn.equalsIgnoreCase("y"));
		System.out.println("you click for exit");

	}

}

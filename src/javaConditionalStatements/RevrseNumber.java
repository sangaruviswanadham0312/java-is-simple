package javaConditionalStatements;

import java.util.Scanner;

public class RevrseNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int n=sc.nextInt();
		int original=n;
		int reverse=0;
		while(n>0) {
			int digit=n%10;
			reverse=reverse*10+digit;
			n=n/10;
		}
		if(original==reverse) {
			System.out.println(" is a Revrese number");
		}else {
			System.out.println(" is not a Revrese number");
		}

	}

}

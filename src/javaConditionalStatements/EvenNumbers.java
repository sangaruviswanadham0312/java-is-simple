package javaConditionalStatements;

import java.util.Scanner;

public class EvenNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int n=sc.nextInt();
		for(int i=1;i<=2;i++) {
			if(i%2==0) {
				System.out.println(i);	
			}
			
		}
	}

}

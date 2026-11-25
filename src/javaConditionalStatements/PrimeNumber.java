package javaConditionalStatements;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int count=0;
		int num=sc.nextInt();
		int cprime=0;
		for(int n=0; cprime<num;n++) {
			count=0;
			for(int i=1;i<=n;i++) {
				if(n%i==0) {
					count++;
				}
				
			}
			if(count==2) {
				System.out.println(n+" is a Prime Number");
			cprime++;
		}
		
		}
		System.out.println(cprime);
	}
}


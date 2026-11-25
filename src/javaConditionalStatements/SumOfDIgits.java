package javaConditionalStatements;

import java.util.Scanner;

public class SumOfDIgits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		long n=sc.nextLong();
		long sumofdigits=sumofdigit(n);
		System.out.println("Sum Of Digites is:"+sumofdigits);
	}
     static long sumofdigit(long n) {
    	 long sum=0;
    	 long r=0;
    	 while(n>0) {
    		 r=n%10;
    		 n=n/10;
    		 sum=sum+r;
    	 }
		return sum;
	}
}

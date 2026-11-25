package arrays;

import java.util.Scanner;

public class PrintEvenNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Arry Size:");
		int size=sc.nextInt();
		int[] arry=new int[size];
		System.out.println("Enter Arry Numbers:");
		for(int i=0;i<size;i++) {
			arry[i]=sc.nextInt();
		}
		System.out.println("Even Numbers");
		for(int a:arry) {
			if(a%2==0) {
				System.out.println(a+" ");
			}
		}
		

	}

}

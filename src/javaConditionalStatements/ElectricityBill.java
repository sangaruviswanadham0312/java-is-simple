package javaConditionalStatements;

import java.util.Scanner;


public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Connection Type ");
		System.out.println("1.Domestic");
		System.out.println("2.Commercial");
		int choice=sc.nextInt();
		System.out.println("Enter the number of units consumed");
		int units=sc.nextInt();
		switch (choice) {
		case 1 -> {
            String connectionType = "Domestic";
            double rate = 0;

            if (units <= 100) {
                rate = 2;
            }  else if(units>300) {
                rate = 3;
            }
            double bill = units * rate;
            System.out.println("Connection Type:"+connectionType);
            System.out.println("Unit Consumed:"+units);
            System.out.println("Rate per Unit:"+rate);
            System.out.println("Total Bill:"+bill); 
		}
		case 2->{
			String connectionType="Commercial";
			double rate=0;
			if(units<=100) {
				rate=4;
			}else if(units<=300) {
				rate=6;
			}else {
				rate=8;
			}
			double bill=units*rate;
			System.out.println("Connection Type:"+connectionType);
            System.out.println("Unit Consumed:"+units);
            System.out.println("Rate per Unit:"+rate);
            System.out.println("Total Bill:"+bill); 
		}
		default ->System.out.println("Invalid Connection Type");
		}
		
		}
	}



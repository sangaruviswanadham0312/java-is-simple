package javaprogramming;
import java.util.Scanner;

public class Railway {
	String passengerName;
	int age;
	String source;
	String destination;
	
	public Railway(String passengerName,int age,String source,String destination) {
		this.passengerName=passengerName;
		this.age=age;
		this.source=source;
		this.destination=destination;
	}
}
 class Ticket extends Railway {
	 int numberOfTickets;
	 double price;
	 double amount;
	public Ticket(String passengerName,int age,String source,String destination,int numberOfTickets) {
		super(passengerName,age,source,destination);
		this.numberOfTickets=numberOfTickets;
		this.price=500;
	}
	public void bookTicket(){
		amount=numberOfTickets*price;
		System.out.println("Ticket bocking successfull");
	}
	 void displayBockingDetails(){
		System.out.println("Name:" + passengerName);
		System.out.println("age:"  +age);
		System.out.println("from:" +source);
		System.out.println("to:"+ destination);
		System.out.println("Total Number Of Tickets:" +numberOfTickets);
		System.out.println("Total Amount:" +amount);
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Source: ");
        String source = sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter Number of Tickets: ");
        int tickets = sc.nextInt();

        Ticket ticket = new Ticket(
                name,
                age,
                source,
                destination,
                tickets
        );

        ticket.bookTicket();
        ticket.displayBockingDetails();

        sc.close();
    }
}
	
	

    
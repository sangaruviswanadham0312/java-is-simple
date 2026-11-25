package oops.Exception;
import java.util.Scanner;
class Passenger {
    String name;
    int age;
    double ticketPrice;
    String bookingStatus;
    Passenger(String name, int age, double ticketPrice) {
        this.name = name;
        this.age = age;
        this.ticketPrice = ticketPrice;
        this.bookingStatus = "Confirmed";
    }
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Booking Status: " + bookingStatus);
        System.out.println("----------------------");
    }
}

public class RailwayReservation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Passenger[] arr = new Passenger[-5];
        }
        catch (NegativeArraySizeException e) {
            System.out.println("Array size cannot be negative");
        }

        System.out.print("Enter number of passengers: ");
        int n = sc.nextInt();

        Passenger[] passengers = new Passenger[n];
        double totalAmount = 0;
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            System.out.print("Enter passenger name: ");
            String name = sc.nextLine();
            System.out.print("Enter passenger age: ");
            int age = sc.nextInt();
            System.out.print("Enter ticket price: ");
            String price = sc.next();
            double ticketPrice = 0;
            try {
                ticketPrice = Double.parseDouble(price);
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid ticket price");
            }
            passengers[i] = new Passenger(name, age, ticketPrice);
            totalAmount = totalAmount + ticketPrice;
        }
        System.out.println("\nPassenger Details");
        for (int i = 0; i < n; i++) {
            passengers[i].displayDetails();
        }
        System.out.println("Total Booking Amount: " + totalAmount); 
        try {
            Passenger p = null;
            System.out.println(p.name);
        }
        catch (NullPointerException e) {
            System.out.println("Passenger reference is null");
        }
        sc.nextLine();
        System.out.print("Enter passenger name to search: ");
        String search = sc.nextLine();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (passengers[i].name.equalsIgnoreCase(search)) {
                System.out.println("Passenger Found");
                passengers[i].displayDetails();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Passenger Not Found");
        }
        sc.close();
    }
}
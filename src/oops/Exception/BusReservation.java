package oops.Exception;

import java.util.Scanner;
class BusPassenger {
    String name;
    int age;
    String destination;
    double ticketPrice;
    String bookingStatus;
    BusPassenger(String name, int age, String destination,
                 double ticketPrice) {
        this.name = name;
        this.age = age;
        this.destination = destination;
        this.ticketPrice = ticketPrice;
        this.bookingStatus = "Confirmed";
    }
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Destination: " + destination);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Booking Status: " + bookingStatus);
        System.out.println("---------------------------");
    }
}

public class BusReservation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== BUS RESERVATION SYSTEM =====");
        try {
            System.out.print("Enter number of passengers: ");
            int n = Integer.parseInt(sc.nextLine());
            if (n <= 0) {
                throw new IllegalArgumentException(
                    "Passenger count must be greater than zero");
            }
            BusPassenger[] passengers = new BusPassenger[n];
            double totalAmount = 0;
            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter Passenger " + (i + 1) + " Details");
                System.out.print("Enter passenger name: ");
                String name = sc.nextLine();
                System.out.print("Enter passenger age: ");
                int age = Integer.parseInt(sc.nextLine());
                if (age <= 0) {
                    throw new IllegalArgumentException("Invalid age");
                }
                System.out.print("Enter destination: ");
                String destination = sc.nextLine();
                System.out.print("Enter ticket price: ");
                double ticketPrice = Double.parseDouble(sc.nextLine());

                if (!Double.isFinite(ticketPrice) || ticketPrice <= 0) {
                    throw new IllegalArgumentException("Invalid ticket price");
                }
                passengers[i] = new BusPassenger(
                    name, age, destination, ticketPrice);

                totalAmount += ticketPrice;
            }
            System.out.println("\n===== PASSENGER DETAILS =====");

            for (int i = 0; i < n; i++) {
                passengers[i].displayDetails();
            }

            System.out.println("Total Booking Amount: " + totalAmount);

            System.out.print("\nEnter passenger name to search: ");
            String search = sc.nextLine();
            boolean found = false;
            for (int i = 0; i < n; i++) {
                if (passengers[i].name.equalsIgnoreCase(search)) {
                    System.out.println("\nPassenger Found");
                    passengers[i].displayDetails();
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Passenger Not Found");
            }
        }
        catch (NumberFormatException e) {
            System.out.println("Invalid numeric input");
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        finally {
            sc.close();
            System.out.println("\nThank you for using Bus Reservation System");
        }
    }
}
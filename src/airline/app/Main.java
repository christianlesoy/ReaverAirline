
package airline.app;

import java.util.Scanner;
import airline.model.Seat;
import airline.model.EconomySeat;
import airline.model.BusinessSeat;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Seat[] seats = {
            new BusinessSeat("1A", 7500.00),
            new BusinessSeat("1B", 7500.00),
            new EconomySeat("2A", 3500.00),
            new EconomySeat("2B", 3500.00),
            new EconomySeat("3A", 3500.00),
            new EconomySeat("3B", 3500.00)
        };

        boolean running = true;

        while (running) {

            System.out.println("\n===== REAVER AIRLINE =====");
            System.out.println("1. View seats");
            System.out.println("2. Book a seat");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    System.out.printf(
                        "%-10s %-12s %-13s %-12s%n",
                        "Seat",
                        "Class",
                        "Fare",
                        "Status"
                    );

                    System.out.println(
                        "-----------------------------------------------------"
                    );

                    for (Seat seat : seats) {
                        seat.displayInfo();
                    }
                    break;

                case "2":
                    System.out.print("Enter seat number: ");

                    String requestedSeat = scanner.nextLine().trim();

                    Seat selectedSeat = findSeat(seats, requestedSeat);

                    if (selectedSeat == null) {

                        System.out.println(
                            "Seat not found. Please check the seat number."
                        );

                    } else if (selectedSeat.book()) {

                        System.out.println(
                            "Seat " + requestedSeat.toUpperCase()
                                + " has been booked."
                        );

                    } else {

                        System.out.println(
                            "Seat " + requestedSeat.toUpperCase()
                                + " is already booked."
                        );
                    }
                    break;

                case "0":
                    running = false;

                    System.out.println(
                        "Thank you for using ReaverAirline!"
                    );
                    break;

                default:
                    System.out.println(
                        "Invalid choice. Please enter 1, 2, or 0."
                    );
            }
        }

        scanner.close();
    }

    private static Seat findSeat(Seat[] seats, String seatNumber) {

        for (Seat seat : seats) {

            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }

        return null;
    }
}

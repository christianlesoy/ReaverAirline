
package airline.app;

import java.util.Scanner;

import airline.model.Flight;
import airline.model.Seat;
import airline.service.FlightService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        FlightService flightService = new FlightService();

        boolean running = true;

        while (running) {

            System.out.println("\n===== AVAILABLE FLIGHTS =====");

            flightService.displayFlights();

            Flight selectedFlight = selectFlight(scanner, flightService);

            if (selectedFlight == null) {
                running = false;
                break;
            }

            boolean flightMenu = true;

            while (flightMenu) {

                System.out.println("\n===== REAVER AIRLINE =====");
                System.out.println(
                    "Selected Flight: " + selectedFlight.getFlightNumber()
                );

                System.out.println("1. View seats");
                System.out.println("2. Book a seat");
                System.out.println("3. Choose another flight");
                System.out.println("0. Exit");

                String choice = readValidChoice(
                    scanner,
                    "Choose an option: ",
                    "1", "2", "3", "0"
                );

                switch (choice) {

                    case "1":
                        displaySeats(selectedFlight);
                        break;

                    case "2":
                        bookSeat(scanner, selectedFlight);
                        break;

                    case "3":
                        flightMenu = false;
                        break;

                    case "0":
                        flightMenu = false;
                        running = false;

                        System.out.println(
                            "Thank you for using ReaverAirline!"
                        );
                        break;

                    default:
                        break;
                }
            }
        }

        scanner.close();
    }

    private static Flight selectFlight(
        Scanner scanner,
        FlightService flightService
    ) {

        while (true) {

            System.out.print(
                "Enter flight number to continue (or 0 to exit): "
            );

            String input = scanner.nextLine().trim();

            if (input.equals("0")) {

                System.out.println(
                    "Thank you for using ReaverAirline!"
                );

                return null;
            }

            Flight flight = flightService.findFlight(input);

            if (flight != null) {
                return flight;
            }

            System.out.println(
                "Invalid flight number. Please choose a flight from the list."
            );
        }
    }

    private static String readValidChoice(
        Scanner scanner,
        String prompt,
        String... validChoices
    ) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            for (String validChoice : validChoices) {

                if (input.equals(validChoice)) {
                    return input;
                }
            }

            System.out.println(
                "Invalid input. Please enter one of the available options."
            );
        }
    }

    private static void displaySeats(Flight flight) {

        System.out.println(
            "\nSeats for Flight " + flight.getFlightNumber()
        );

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

        for (Seat seat : flight.getSeats()) {
            seat.displayInfo();
        }
    }

    private static void bookSeat(
        Scanner scanner,
        Flight flight
    ) {

        while (true) {

            System.out.print(
                "Enter seat number to book (or 0 to cancel): "
            );

            String requestedSeat = scanner.nextLine().trim();

            if (requestedSeat.equals("0")) {

                System.out.println("Booking attempt cancelled.");
                return;
            }

            Seat selectedSeat = findSeat(
                flight.getSeats(),
                requestedSeat
            );

            if (selectedSeat == null) {

                System.out.println(
                    "Invalid seat number. Please enter an available seat from the list."
                );

                continue;
            }

            if (selectedSeat.isBooked()) {

                System.out.println(
                    "That seat is already booked. Please choose another seat."
                );

                continue;
            }

            if (selectedSeat.book()) {

                System.out.println(
                    "Seat " + selectedSeat.getSeatNumber()
                    + " on flight " + flight.getFlightNumber()
                    + " has been booked."
                );

                return;
            }
        }
    }

    private static Seat findSeat(
        Seat[] seats,
        String seatNumber
    ) {

        for (Seat seat : seats) {

            if (seat.getSeatNumber().equalsIgnoreCase(seatNumber)) {
                return seat;
            }
        }

        return null;
    }
}

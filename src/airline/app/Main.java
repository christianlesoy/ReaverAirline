
package airline.app;

import java.util.Scanner;

import airline.model.Flight;
import airline.model.Passenger;
import airline.model.Seat;
import airline.service.FlightService;
import airline.service.BookingService;
import airline.service.FareService;
import airline.service.TicketService;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        FlightService flightService = new FlightService();
        BookingService bookingService = new BookingService();
        FareService fareService = new FareService();
        TicketService ticketService = new TicketService();

        boolean running = true;

        while (running) {

            System.out.println("\n===== AVAILABLE FLIGHTS =====");

            flightService.displayFlights();

            Flight selectedFlight = selectFlight(
                scanner,
                flightService
            );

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
                System.out.println("3. View passenger details");
                System.out.println("4. View all bookings");
                System.out.println("5. Choose another flight");
                System.out.println("0. Exit");

                String choice = readValidChoice(
                    scanner,
                    "Choose an option: ",
                    "1", "2", "3", "4", "5", "0"
                );

                switch (choice) {

                    case "1":
                        displaySeats(selectedFlight);
                        break;

                    case "2":
                        bookSeat(
                            scanner,
                            selectedFlight,
                            fareService,
                            ticketService
                        );
                        break;

                    case "3":
                        viewPassengerDetails(scanner, selectedFlight);
                        break;

                    case "4":
                        bookingService.displayBookings(selectedFlight);
                        break;

                    case "5":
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
        Flight flight,
        FareService fareService,
        TicketService ticketService
    ) {

        Seat selectedSeat;

        while (true) {

            System.out.print(
                "Enter seat number to book (or 0 to cancel): "
            );

            String requestedSeat = scanner.nextLine().trim();

            if (requestedSeat.equals("0")) {

                System.out.println("Booking attempt cancelled.");

                return;
            }

            selectedSeat = findSeat(
                flight.getSeats(),
                requestedSeat
            );

            if (selectedSeat == null) {

                System.out.println(
                    "Invalid seat number. Please enter a seat from the list."
                );

                continue;
            }

            if (selectedSeat.isBooked()) {

                System.out.println(
                    "That seat is already booked. Please choose another seat."
                );

                continue;
            }

            break;
        }

        System.out.println("\n===== ENTER PASSENGER INFORMATION =====");

        String fullName = readValidName(scanner);
        int age = readValidAge(scanner);
        String contactNumber = readValidContactNumber(scanner);

        Passenger passenger = new Passenger(
            fullName,
            age,
            contactNumber
        );

        String bookingReference =
            ticketService.generateBookingReference();

        if (selectedSeat.book(passenger, bookingReference)) {

            double fare = fareService.calculateFare(selectedSeat);

            String seatClass = fareService.getSeatClass(selectedSeat);

            System.out.println("\n===== BOOKING CONFIRMATION =====");

            System.out.println(
                "Flight: " + flight.getFlightNumber()
            );

            System.out.println(
                "Seat: " + selectedSeat.getSeatNumber()
            );

            System.out.println(
                "Passenger: " + passenger.getFullName()
            );

            System.out.println(
                "Seat Class: " + seatClass
            );

            System.out.printf(
                "Fare: PHP %.2f%n",
                fare
            );

            System.out.println(
                "Booking Reference: " + bookingReference
            );

            System.out.println("Booking successful!");

            ticketService.displayTicket(
                flight,
                selectedSeat,
                passenger,
                bookingReference,
                fareService
            );

        } else {

            System.out.println(
                "Unable to complete booking. Please try again."
            );
        }
    }

    private static String readValidName(Scanner scanner) {

        while (true) {

            System.out.print("Enter full name: ");

            String name = scanner.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println(
                "Name cannot be empty. Please enter your full name."
            );
        }
    }

    private static int readValidAge(Scanner scanner) {

        while (true) {

            System.out.print("Enter age: ");

            String input = scanner.nextLine().trim();

            try {

                int age = Integer.parseInt(input);

                if (age >= 1 && age <= 120) {
                    return age;
                }

                System.out.println(
                    "Invalid age. Please enter an age between 1 and 120."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid input. Please enter your age using numbers."
                );
            }
        }
    }

    private static String readValidContactNumber(Scanner scanner) {

        while (true) {

            System.out.print("Enter contact number (7-15 digits): ");

            String contactNumber = scanner.nextLine().trim();

            if (contactNumber.matches("[0-9]{7,15}")) {
                return contactNumber;
            }

            System.out.println(
                "Invalid contact number. Enter 7 to 15 digits only."
            );
        }
    }

    private static void viewPassengerDetails(
        Scanner scanner,
        Flight flight
    ) {

        while (true) {

            System.out.print(
                "Enter booked seat number to view passenger details (or 0 to return): "
            );

            String seatNumber = scanner.nextLine().trim();

            if (seatNumber.equals("0")) {
                return;
            }

            Seat seat = findSeat(
                flight.getSeats(),
                seatNumber
            );

            if (seat == null) {

                System.out.println(
                    "Invalid seat number. Please try again."
                );

                continue;
            }

            if (!seat.isBooked() || seat.getPassenger() == null) {

                System.out.println(
                    "This seat has no passenger booking yet."
                );

                return;
            }

            System.out.println(
                "\nFlight: " + flight.getFlightNumber()
            );

            System.out.println(
                "Seat: " + seat.getSeatNumber()
            );

            seat.getPassenger().displayInfo();

            return;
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

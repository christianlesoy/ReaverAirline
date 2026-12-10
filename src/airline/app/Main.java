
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
                System.out.println("6. Cancel booking");
                System.out.println("7. Look up booking");
                System.out.println("0. Exit");

                String choice = readValidChoice(
                    scanner,
                    "Choose an option: ",
                    "1", "2", "3", "4", "5", "6", "7", "0"
                );

                switch (choice) {

                    case "1":
                        displaySeats(selectedFlight);
                        pauseBeforeMenu(scanner);
                        break;

                    case "2":
                        bookSeats(
                            scanner,
                            selectedFlight,
                            fareService,
                            ticketService
                        );
                        pauseBeforeMenu(scanner);
                        break;

                    case "3":
                        viewPassengerDetails(scanner, selectedFlight);
                        pauseBeforeMenu(scanner);
                        break;

                    case "4":
                        bookingService.displayBookings(selectedFlight);
                        pauseBeforeMenu(scanner);
                        break;

                    case "5":
                        flightMenu = false;
                        break;

                    case "6":
                        cancelBooking(
                            scanner,
                            flightService,
                            bookingService,
                            fareService
                        );
                        pauseBeforeMenu(scanner);
                        break;

                    case "7":
                        lookupBooking(
                            scanner,
                            flightService,
                            bookingService,
                            fareService
                        );
                        pauseBeforeMenu(scanner);
                        break;

                    case "0":
                        flightMenu = false;
                        running = false;

                        System.out.println(
                            "\nThank you for using ReaverAirline!"
                        );
                        break;

                    default:
                        break;
                }
            }
        }

        scanner.close();
    }

    private static void pauseBeforeMenu(Scanner scanner) {

        System.out.println();

        System.out.print(
            "Press ENTER to return to the menu..."
        );

        scanner.nextLine();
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
            "\n===== SEATS FOR FLIGHT " + flight.getFlightNumber() + " ====="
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

    private static void bookSeats(
        Scanner scanner,
        Flight flight,
        FareService fareService,
        TicketService ticketService
    ) {

        int passengerCount = readPassengerCount(scanner);

        if (passengerCount == 0) {
            System.out.println("Booking process cancelled.");
            return;
        }

        int availableSeatCount = countAvailableSeats(flight);

        if (availableSeatCount < passengerCount) {

            System.out.println(
                "Not enough available seats for " + passengerCount
                    + " passenger(s). Available seats: " + availableSeatCount
            );

            System.out.println("No seats have been booked.");
            return;
        }

        Seat[] selectedSeats = new Seat[passengerCount];
        Passenger[] passengers = new Passenger[passengerCount];
        String[] bookingReferences = new String[passengerCount];

        System.out.println("\n===== SELECT SEATS =====");

        System.out.println(
            "Choose " + passengerCount + " different available seat(s)."
        );

        System.out.println(
            "Enter 0 at any seat prompt to cancel the entire booking."
        );

        for (int i = 0; i < passengerCount; i++) {

            Seat selectedSeat = selectSeatForPassenger(
                scanner,
                flight,
                selectedSeats,
                i
            );

            if (selectedSeat == null) {

                System.out.println(
                    "Booking process cancelled. No seats were booked."
                );

                return;
            }

            selectedSeats[i] = selectedSeat;
        }

        System.out.println("\n===== ENTER PASSENGER INFORMATION =====");

        for (int i = 0; i < passengerCount; i++) {

            System.out.println(
                "\nPassenger " + (i + 1) + " of " + passengerCount
            );

            System.out.println(
                "Selected Seat: " + selectedSeats[i].getSeatNumber()
            );

            String fullName = readValidName(scanner);
            int age = readValidAge(scanner);
            String contactNumber = readValidContactNumber(scanner);

            passengers[i] = new Passenger(
                fullName,
                age,
                contactNumber
            );
        }

        ticketService.displayBookingSummary(
            flight,
            selectedSeats,
            passengers,
            fareService
        );

        boolean confirmed = readBookingConfirmation(scanner);

        if (!confirmed) {

            System.out.println(
                "Booking cancelled. No seats have been reserved."
            );

            return;
        }

        for (Seat selectedSeat : selectedSeats) {

            if (selectedSeat.isBooked()) {

                System.out.println(
                    "A selected seat is no longer available. No tickets were issued."
                );

                return;
            }
        }

        boolean allBookingsSuccessful = true;

        for (int i = 0; i < passengerCount; i++) {

            bookingReferences[i] =
                ticketService.generateBookingReference();

            if (!selectedSeats[i].book(
                passengers[i],
                bookingReferences[i]
            )) {

                allBookingsSuccessful = false;
                break;
            }
        }

        if (!allBookingsSuccessful) {

            System.out.println(
                "The booking could not be completed for every passenger."
            );

            return;
        }

        System.out.println(
            "\nAll passenger bookings were successful!"
        );

        System.out.println(
            "Generating individual passenger tickets..."
        );

        for (int i = 0; i < passengerCount; i++) {

            ticketService.displayTicket(
                flight,
                selectedSeats[i],
                passengers[i],
                bookingReferences[i],
                fareService
            );
        }

        double totalFare = calculateTotalFare(
            selectedSeats,
            fareService
        );

        System.out.printf(
            "\nTOTAL GROUP FARE: PHP %.2f%n",
            totalFare
        );
    }

    private static int readPassengerCount(Scanner scanner) {

        while (true) {

            System.out.print(
                "How many passengers would you like to book for? (1-3, or 0 to cancel): "
            );

            String input = scanner.nextLine().trim();

            try {

                int count = Integer.parseInt(input);

                if (count >= 0 && count <= 3) {
                    return count;
                }

                System.out.println(
                    "Invalid number. Please enter a number from 1 to 3, or 0 to cancel."
                );

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid input. Please enter a whole number."
                );
            }
        }
    }

    private static int countAvailableSeats(Flight flight) {

        int count = 0;

        for (Seat seat : flight.getSeats()) {

            if (!seat.isBooked()) {
                count++;
            }
        }

        return count;
    }

    private static Seat selectSeatForPassenger(
        Scanner scanner,
        Flight flight,
        Seat[] previouslySelectedSeats,
        int currentPassengerIndex
    ) {

        while (true) {

            System.out.print(
                "Enter seat number for Passenger "
                    + (currentPassengerIndex + 1)
                    + " (or 0 to cancel): "
            );

            String requestedSeat = scanner.nextLine().trim();

            if (requestedSeat.equals("0")) {
                return null;
            }

            Seat selectedSeat = findSeat(
                flight.getSeats(),
                requestedSeat
            );

            if (selectedSeat == null) {

                System.out.println(
                    "Invalid seat number. Please choose a seat from the list."
                );

                continue;
            }

            if (selectedSeat.isBooked()) {

                System.out.println(
                    "That seat is already booked. Please choose another seat."
                );

                continue;
            }

            if (isAlreadySelected(
                selectedSeat,
                previouslySelectedSeats,
                currentPassengerIndex
            )) {

                System.out.println(
                    "You already selected that seat for another passenger."
                );

                continue;
            }

            return selectedSeat;
        }
    }

    private static boolean isAlreadySelected(
        Seat seat,
        Seat[] selectedSeats,
        int numberAlreadySelected
    ) {

        for (int i = 0; i < numberAlreadySelected; i++) {

            if (selectedSeats[i] == seat) {
                return true;
            }
        }

        return false;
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

    private static boolean readBookingConfirmation(Scanner scanner) {

        while (true) {

            System.out.print(
                "Are you sure you want to book these passengers on this flight? (Y/N): "
            );

            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("Y")) {
                return true;
            }

            if (answer.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println(
                "Invalid input. Please enter Y or N."
            );
        }
    }

    private static double calculateTotalFare(
        Seat[] selectedSeats,
        FareService fareService
    ) {

        double total = 0.0;

        for (Seat seat : selectedSeats) {
            total += fareService.calculateFare(seat);
        }

        return total;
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

    private static void lookupBooking(
        Scanner scanner,
        FlightService flightService,
        BookingService bookingService,
        FareService fareService
    ) {

        System.out.println("\n===== BOOKING LOOKUP =====");

        System.out.println(
            "Search for a booking using its unique booking reference."
        );

        System.out.println("Enter 0 to return without searching.");

        System.out.print("Enter booking reference: ");

        String reference = scanner.nextLine().trim();

        if (reference.equals("0")) {
            System.out.println("Booking lookup cancelled.");
            return;
        }

        Flight bookingFlight = bookingService.findFlightForBooking(
            flightService.getFlights(),
            reference
        );

        if (bookingFlight == null) {
            System.out.println(
                "No active booking was found with that reference."
            );
            return;
        }

        Seat seat = bookingService.findBookingByReference(
            bookingFlight,
            reference
        );

        bookingService.displayBookingDetails(
            bookingFlight,
            seat,
            fareService
        );
    }

    private static void cancelBooking(
        Scanner scanner,
        FlightService flightService,
        BookingService bookingService,
        FareService fareService
    ) {

        System.out.println("\n===== CANCEL BOOKING =====");

        System.out.println(
            "You can cancel a booking from any available flight."
        );

        System.out.println("Enter 0 to return without cancelling.");

        System.out.print("Enter booking reference: ");

        String reference = scanner.nextLine().trim();

        if (reference.equals("0")) {
            System.out.println("Cancellation process cancelled.");
            return;
        }

        Flight bookingFlight = bookingService.findFlightForBooking(
            flightService.getFlights(),
            reference
        );

        if (bookingFlight == null) {

            System.out.println(
                "No active booking was found with that reference."
            );

            return;
        }

        Seat seat = bookingService.findBookingByReference(
            bookingFlight,
            reference
        );

        bookingService.displayBookingDetails(
            bookingFlight,
            seat,
            fareService
        );

        String confirmation = readValidChoice(
            scanner,
            "Are you sure you want to cancel this booking? (Y/N): ",
            "Y", "N"
        );

        if (confirmation.equalsIgnoreCase("N")) {

            System.out.println(
                "Cancellation declined. Your booking remains active."
            );

            return;
        }

        if (bookingService.cancelBooking(seat)) {

            System.out.println("\nBooking successfully cancelled.");

            System.out.println(
                "Seat " + seat.getSeatNumber()
                    + " on flight " + bookingFlight.getFlightNumber()
                    + " is now available again."
            );

        } else {

            System.out.println(
                "Unable to cancel this booking. Please try again."
            );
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
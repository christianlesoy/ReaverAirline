package airline.service;

import airline.model.Flight;
import airline.model.Passenger;
import airline.model.Seat;

public class BookingService {

    public void displayBookings(Flight flight) {

        int bookingCount = 0;

        System.out.println(
            "\n===== BOOKINGS FOR " + flight.getFlightNumber() + " ====="
        );

        System.out.println(
            "Route: " + flight.getOrigin() + " to " + flight.getDestination()
        );

        System.out.println(
            "Departure: " + flight.getDepartureTime()
        );

        System.out.println();

        System.out.printf(
            "%-10s %-20s %-16s %-12s%n",
            "Seat",
            "Passenger",
            "Booking Ref",
            "Status"
        );

        System.out.println(
            "------------------------------------------------------------------"
        );

        for (Seat seat : flight.getSeats()) {

            Passenger passenger = seat.getPassenger();

            if (seat.isBooked() && passenger != null) {

                System.out.printf(
                    "%-10s %-20s %-16s %-12s%n",
                    seat.getSeatNumber(),
                    passenger.getFullName(),
                    seat.getBookingReference(),
                    "Booked"
                );

                bookingCount++;
            }
        }

        if (bookingCount == 0) {

            System.out.println(
                "No bookings have been made for this flight yet."
            );
        }

        System.out.println(
            "------------------------------------------------------------------"
        );

        System.out.println(
            "Total bookings: " + bookingCount
        );
    }

    public Seat findBookingByReference(
        Flight flight,
        String bookingReference
    ) {

        if (flight == null || bookingReference == null) {
            return null;
        }

        for (Seat seat : flight.getSeats()) {

            if (seat.isBooked()
                && seat.getBookingReference() != null
                && seat.getBookingReference().equalsIgnoreCase(
                    bookingReference
                )) {

                return seat;
            }
        }

        return null;
    }

    public Flight findFlightForBooking(
        Flight[] flights,
        String bookingReference
    ) {

        if (flights == null || bookingReference == null
            || bookingReference.trim().isEmpty()) {
            return null;
        }

        for (Flight flight : flights) {

            if (findBookingByReference(flight, bookingReference) != null) {
                return flight;
            }
        }

        return null;
    }

    public void displayBookingDetails(
        Flight flight,
        Seat seat,
        FareService fareService
    ) {

        if (flight == null || seat == null || !seat.isBooked()
            || seat.getPassenger() == null) {

            System.out.println("Booking details are not available.");
            return;
        }

        Passenger passenger = seat.getPassenger();

        System.out.println("\n===== BOOKING DETAILS =====");

        System.out.println(
            "Booking Reference: " + seat.getBookingReference()
        );

        System.out.println(
            "Booking Status: Active"
        );

        System.out.println(
            "Passenger Name: " + passenger.getFullName()
        );

        System.out.println(
            "Flight Number: " + flight.getFlightNumber()
        );

        System.out.println(
            "Origin: " + flight.getOrigin()
        );

        System.out.println(
            "Destination: " + flight.getDestination()
        );

        System.out.println(
            "Departure Time: " + flight.getDepartureTime()
        );

        System.out.println(
            "Seat Number: " + seat.getSeatNumber()
        );

        System.out.println(
            "Seat Class: " + fareService.getSeatClass(seat)
        );

        System.out.printf(
            "Fare: PHP %.2f%n",
            fareService.calculateFare(seat)
        );
    }

    public boolean cancelBooking(Seat seat) {

        if (seat == null || !seat.isBooked()) {
            return false;
        }

        return seat.cancelBooking();
    }
}
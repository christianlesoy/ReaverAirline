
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
            "%-12s %-20s %-25s%n",
            "Seat",
            "Passenger",
            "Status"
        );

        System.out.println(
            "------------------------------------------------------------"
        );

        for (Seat seat : flight.getSeats()) {

            Passenger passenger = seat.getPassenger();

            if (seat.isBooked() && passenger != null) {

                System.out.printf(
                    "%-12s %-20s %-25s%n",
                    seat.getSeatNumber(),
                    passenger.getFullName(),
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
            "------------------------------------------------------------"
        );

        System.out.println(
            "Total bookings: " + bookingCount
        );
    }
}

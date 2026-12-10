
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

    public boolean cancelBooking(Seat seat) {

        if (seat == null || !seat.isBooked()) {
            return false;
        }

        return seat.cancelBooking();
    }
}

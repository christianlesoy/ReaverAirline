
package airline.service;

import java.util.UUID;

import airline.model.Flight;
import airline.model.Seat;
import airline.model.Passenger;

public class TicketService {

    public String generateBookingReference() {

        String reference = UUID.randomUUID()
            .toString()
            .substring(0, 8)
            .toUpperCase();

        return "RA-" + reference;
    }

    public void displayBookingSummary(
        Flight flight,
        Seat[] seats,
        Passenger[] passengers,
        FareService fareService
    ) {

        double totalFare = 0.0;

        System.out.println("\n===== BOOKING SUMMARY =====");

        System.out.println(
            "Flight: " + flight.getFlightNumber()
        );

        System.out.println(
            "Route: " + flight.getOrigin() + " to " + flight.getDestination()
        );

        System.out.println(
            "Departure: " + flight.getDepartureTime()
        );

        System.out.println("--------------------------------------------");

        for (int i = 0; i < seats.length; i++) {

            double fare = fareService.calculateFare(seats[i]);
            totalFare += fare;

            System.out.println(
                "Passenger " + (i + 1) + ": " + passengers[i].getFullName()
            );

            System.out.println(
                "Seat: " + seats[i].getSeatNumber()
            );

            System.out.println(
                "Seat Class: " + fareService.getSeatClass(seats[i])
            );

            System.out.printf(
                "Fare: PHP %.2f%n",
                fare
            );

            System.out.println();
        }

        System.out.println("--------------------------------------------");

        System.out.printf(
            "TOTAL FARE: PHP %.2f%n",
            totalFare
        );

        System.out.println("--------------------------------------------");
    }

    public void displayTicket(
        Flight flight,
        Seat seat,
        Passenger passenger,
        String bookingReference,
        FareService fareService
    ) {

        System.out.println("\n");
        System.out.println("============================================");
        System.out.println("          REAVERAIRLINE TICKET              ");
        System.out.println("============================================");

        System.out.println(
            "Booking Reference : " + bookingReference
        );

        System.out.println("--------------------------------------------");

        System.out.println(
            "Passenger         : " + passenger.getFullName()
        );

        System.out.println(
            "Flight Number     : " + flight.getFlightNumber()
        );

        System.out.println(
            "Origin            : " + flight.getOrigin()
        );

        System.out.println(
            "Destination       : " + flight.getDestination()
        );

        System.out.println(
            "Departure Time    : " + flight.getDepartureTime()
        );

        System.out.println(
            "Seat Number       : " + seat.getSeatNumber()
        );

        System.out.println(
            "Seat Class        : " + fareService.getSeatClass(seat)
        );

        System.out.printf(
            "Fare              : PHP %.2f%n",
            fareService.calculateFare(seat)
        );

        System.out.println("--------------------------------------------");
        System.out.println("       Thank you for choosing ReaverAirline!");
        System.out.println("============================================");
    }
}

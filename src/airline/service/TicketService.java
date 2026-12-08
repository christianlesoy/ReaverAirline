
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

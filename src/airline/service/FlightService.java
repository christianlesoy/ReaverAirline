package airline.service;

import airline.model.Flight;
import airline.model.Seat;
import airline.model.EconomySeat;
import airline.model.BusinessSeat;

public class FlightService {

    private Flight[] flights;

    public FlightService() {

        flights = new Flight[] {
            new Flight(
                "RA101",
                "Cebu",
                "Manila",
                "08:00 AM",
                createSeats()
            ),

            new Flight(
                "RA202",
                "Cebu",
                "Davao",
                "10:30 AM",
                createSeats()
            ),

            new Flight(
                "RA303",
                "Manila",
                "Cebu",
                "02:00 PM",
                createSeats()
            )
        };
    }

    private Seat[] createSeats() {

        return new Seat[] {
            new BusinessSeat("1A", 7500.00),
            new BusinessSeat("1B", 7500.00),

            new EconomySeat("2A", 3500.00),
            new EconomySeat("2B", 3500.00),
            new EconomySeat("3A", 3500.00),
            new EconomySeat("3B", 3500.00)
        };
    }

    public void displayFlights() {

        System.out.printf(
            "%-10s %-15s %-15s %-12s%n",
            "Flight",
            "Origin",
            "Destination",
            "Departure"
        );

        System.out.println(
            "-------------------------------------------------------"
        );

        for (Flight flight : flights) {
            flight.displayInfo();
        }
    }

    public Flight[] getFlights() {
        return flights;
    }

    public Flight findFlight(String flightNumber) {

        for (Flight flight : flights) {

            if (flight.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                return flight;
            }
        }

        return null;
    }
}
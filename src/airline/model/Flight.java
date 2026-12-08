
package airline.model;

public class Flight {

    private String flightNumber;
    private String origin;
    private String destination;
    private String departureTime;
    private Seat[] seats;

    public Flight(
        String flightNumber,
        String origin,
        String destination,
        String departureTime,
        Seat[] seats
    ) {
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.departureTime = departureTime;
        this.seats = seats;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public Seat[] getSeats() {
        return seats;
    }

    public void displayInfo() {

        System.out.printf(
            "%-10s %-15s %-15s %-12s%n",
            flightNumber,
            origin,
            destination,
            departureTime
        );
    }
}

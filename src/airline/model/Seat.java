
package airline.model;

public class Seat {

    private String seatNumber;
    private boolean booked;
    private Passenger passenger;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
        this.passenger = null;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public boolean book(Passenger passenger) {

        if (booked || passenger == null) {
            return false;
        }

        this.passenger = passenger;
        this.booked = true;

        return true;
    }

    public void displayInfo() {

        String status = booked ? "Booked" : "Available";

        System.out.printf(
            "%-10s %-12s%n",
            seatNumber,
            status
        );
    }
}

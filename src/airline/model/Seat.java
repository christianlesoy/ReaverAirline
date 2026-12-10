
package airline.model;

public class Seat {

    private String seatNumber;
    private boolean booked;
    private Passenger passenger;
    private String bookingReference;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
        this.passenger = null;
        this.bookingReference = null;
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

    public String getBookingReference() {
        return bookingReference;
    }

    public boolean book(
        Passenger passenger,
        String bookingReference
    ) {

        if (booked || passenger == null || bookingReference == null) {
            return false;
        }

        this.passenger = passenger;
        this.bookingReference = bookingReference;
        this.booked = true;

        return true;
    }

    public boolean cancelBooking() {

        if (!booked) {
            return false;
        }

        this.passenger = null;
        this.bookingReference = null;
        this.booked = false;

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

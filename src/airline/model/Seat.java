
package airline.model;

public class Seat {

    private String seatNumber;
    private boolean booked;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public boolean book() {
        if (booked) {
            return false;
        }

        booked = true;
        return true;
    }

    public void displayInfo() {
        String status = booked ? "Booked" : "Available";

        System.out.printf("%-10s %-12s%n", seatNumber, status);
    }
}

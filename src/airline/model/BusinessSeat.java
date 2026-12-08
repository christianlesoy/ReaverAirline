
package airline.model;

public class BusinessSeat extends Seat {

    private double fare;

    public BusinessSeat(String seatNumber, double fare) {
        super(seatNumber);
        this.fare = fare;
    }

    public double getFare() {
        return fare;
    }

    @Override
    public void displayInfo() {

        String status = isBooked() ? "Booked" : "Available";

        System.out.printf(
            "%-10s %-12s PHP %-8.2f %-12s%n",
            getSeatNumber(),
            "Business",
            fare,
            status
        );
    }
}

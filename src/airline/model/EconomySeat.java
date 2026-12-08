
package airline.model;

public class EconomySeat extends Seat {

    private double fare;

    public EconomySeat(String seatNumber, double fare) {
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
            "Economy",
            fare,
            status
        );
    }
}

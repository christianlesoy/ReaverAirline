
package airline.service;

import airline.model.BusinessSeat;
import airline.model.EconomySeat;
import airline.model.Seat;

public class FareService {

    public double calculateFare(Seat seat) {

        if (seat instanceof BusinessSeat) {
            return ((BusinessSeat) seat).getFare();
        }

        if (seat instanceof EconomySeat) {
            return ((EconomySeat) seat).getFare();
        }

        return 0.0;
    }

    public String getSeatClass(Seat seat) {

        if (seat instanceof BusinessSeat) {
            return "Business";
        }

        if (seat instanceof EconomySeat) {
            return "Economy";
        }

        return "Unknown";
    }
}

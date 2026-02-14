import java.util.*;

public class Floor {
    int floorNumber;
    List<ParkingSpot> spots = new ArrayList<>();

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;

        // 10 small + 10 big spots
        for (int i = 1; i <= 10; i++) spots.add(new ParkingSpot(i, "SMALL"));
        for (int i = 11; i <= 20; i++) spots.add(new ParkingSpot(i, "BIG"));
    }

    public ParkingSpot getAvailableSpot(String carType) {
        for (ParkingSpot spot : spots) {
            if (!spot.isOccupied && spot.size.equals(carType)) {
                return spot;
            }
        }
        return null;
    }
}

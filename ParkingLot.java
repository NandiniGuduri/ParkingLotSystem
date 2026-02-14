import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingLot {

    List<Floor> floors = new ArrayList<>();
    Map<String, ParkingSpot> parkedCars = new HashMap<>();

    public ParkingLot() {
        for (int i = 1; i <= 5; i++) {
            floors.add(new Floor(i));
        }
    }

    public String parkCar(String carNumber, String type) {
        Car car = new Car(carNumber, type);

        for (Floor floor : floors) {
            ParkingSpot spot = floor.getAvailableSpot(type);
            if (spot != null) {
                spot.parkCar(car);
                parkedCars.put(carNumber, spot);
                return "Car parked at Floor " + floor.floorNumber +
                       ", Spot " + spot.spotNumber;
            }
        }
        return "No available spot for " + type + " car.";
    }

    public String removeCar(String carNumber) {
        ParkingSpot spot = parkedCars.get(carNumber);
        if (spot == null) return "Car not found!";

        LocalDateTime entry = spot.parkedCar.entryTime;
        long hours = Duration.between(entry, LocalDateTime.now()).toHours();
        if (hours == 0) hours = 1;

        int fee = spot.size.equals("SMALL") ? (int) hours * 20 : (int) hours * 40;

        spot.removeCar();
        parkedCars.remove(carNumber);

        return "Parking time: " + hours + " hrs | Fee: ₹" + fee;
    }

    public String showAvailability() {
        StringBuilder sb = new StringBuilder();
        for (Floor floor : floors) {
            long free = floor.spots.stream().filter(s -> !s.isOccupied).count();
            sb.append("Floor ").append(floor.floorNumber)
              .append(" free spots: ").append(free).append("\n");
        }
        return sb.toString();
    }
}


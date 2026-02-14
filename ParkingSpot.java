public class ParkingSpot {
    int spotNumber;
    String size; // SMALL or BIG
    boolean isOccupied;
    Car parkedCar;

    public ParkingSpot(int spotNumber, String size) {
        this.spotNumber = spotNumber;
        this.size = size;
        this.isOccupied = false;
    }

    public boolean parkCar(Car car) {
        if (!isOccupied && car.type.equals(size)) {
            parkedCar = car;
            isOccupied = true;
            return true;
        }
        return false;
    }

    public void removeCar() {
        parkedCar = null;
        isOccupied = false;
    }
}

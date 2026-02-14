import java.time.LocalDateTime;

public class Car {
    String carNumber;
    String type; // SMALL or BIG
    LocalDateTime entryTime;

    public Car(String carNumber, String type) {
        this.carNumber = carNumber;
        this.type = type;
        this.entryTime = LocalDateTime.now();
    }
}

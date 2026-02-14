import java.awt.*;
import javax.swing.*;

public class ParkingLotGUI extends JFrame {

    ParkingLot lot = new ParkingLot();
    JTextField carField = new JTextField(10);
    JComboBox<String> typeBox = new JComboBox<>(new String[]{"SMALL", "BIG"});
    JTextArea output = new JTextArea(10, 30);

    public ParkingLotGUI() {
        setTitle("Parking Lot Management System");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("Car Number:"));
        add(carField);
        add(new JLabel("Car Type:"));
        add(typeBox);

        JButton parkBtn = new JButton("Park Car");
        JButton removeBtn = new JButton("Remove Car");
        JButton showBtn = new JButton("Show Availability");

        add(parkBtn);
        add(removeBtn);
        add(showBtn);

        add(new JScrollPane(output));

        parkBtn.addActionListener(e -> {
            String result = lot.parkCar(carField.getText(), typeBox.getSelectedItem().toString());
            output.setText(result);
        });

        removeBtn.addActionListener(e -> {
            String result = lot.removeCar(carField.getText());
            output.setText(result);
        });

        showBtn.addActionListener(e -> {
            output.setText(lot.showAvailability());
        });
    }

    public static void main(String[] args) {
        new ParkingLotGUI().setVisible(true);
    }
}

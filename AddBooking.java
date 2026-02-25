import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class AddBooking extends JFrame implements ActionListener {

    JComboBox<String> destinationBox;
    JTextField daysField;
    JLabel totalCostLabel;
    JButton calculateButton, saveButton;

    int userId;
    double totalCost = 0;

    public AddBooking(int userId) {

        this.userId = userId;

        setTitle("Add Booking");
        setSize(400, 300);
        setLayout(null);

        JLabel destLabel = new JLabel("Destination:");
        destLabel.setBounds(30, 30, 100, 25);
        add(destLabel);

        String[] destinations = {"Goa", "Manali", "Delhi", "Mumbai"};
        destinationBox = new JComboBox<>(destinations);
        destinationBox.setBounds(150, 30, 150, 25);
        add(destinationBox);

        JLabel daysLabel = new JLabel("No. of Days:");
        daysLabel.setBounds(30, 70, 100, 25);
        add(daysLabel);

        daysField = new JTextField();
        daysField.setBounds(150, 70, 150, 25);
        add(daysField);

        calculateButton = new JButton("Calculate Cost");
        calculateButton.setBounds(100, 110, 150, 30);
        calculateButton.addActionListener(this);
        add(calculateButton);

        totalCostLabel = new JLabel("Total Cost: ₹0");
        totalCostLabel.setBounds(130, 150, 200, 25);
        add(totalCostLabel);

        saveButton = new JButton("Save Booking");
        saveButton.setBounds(120, 190, 150, 30);
        saveButton.addActionListener(e -> saveBooking());
        add(saveButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String destination = destinationBox.getSelectedItem().toString();
        int days = Integer.parseInt(daysField.getText());

        int perDayCost = 0;

        switch (destination) {
            case "Goa": perDayCost = 3000; break;
            case "Manali": perDayCost = 2500; break;
            case "Delhi": perDayCost = 2000; break;
            case "Mumbai": perDayCost = 3500; break;
        }

        totalCost = perDayCost * days;

        totalCostLabel.setText("Total Cost: ₹" + totalCost);
    }

    private void saveBooking() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO bookings (user_id, destination, days, total_cost) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, userId);
            pst.setString(2, destinationBox.getSelectedItem().toString());
            pst.setInt(3, Integer.parseInt(daysField.getText()));
            pst.setDouble(4, totalCost);

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Booking Saved Successfully!");

            dispose();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
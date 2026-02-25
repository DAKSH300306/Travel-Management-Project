import javax.swing.*;
import java.awt.event.*;

public class Dashboard extends JFrame {

    int userId;

    public Dashboard(int userId) {
        this.userId = userId;

        setTitle("Dashboard");
        setSize(400, 300);
        setLayout(null);

        JButton addBooking = new JButton("Add Booking");
        addBooking.setBounds(100, 50, 200, 40);
        add(addBooking);

        JButton viewBooking = new JButton("View Bookings");
        viewBooking.setBounds(100, 120, 200, 40);
        add(viewBooking);

        addBooking.addActionListener(e -> new AddBooking(userId));
        viewBooking.addActionListener(e -> new ViewBookings(userId));

        setVisible(true);
    }
}
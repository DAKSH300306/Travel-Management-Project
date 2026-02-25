import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ViewBookings extends JFrame {

    int userId;
    JTable table;
    DefaultTableModel model;

    public ViewBookings(int userId) {

        this.userId = userId;

        setTitle("View Bookings");
        setSize(600, 400);
        setLayout(null);

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Booking ID");
        model.addColumn("Destination");
        model.addColumn("Days");
        model.addColumn("Total Cost");

        JScrollPane pane = new JScrollPane(table);
        pane.setBounds(20, 30, 540, 300);
        add(pane);

        loadBookings();

        setVisible(true);
    }

    private void loadBookings() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT booking_id, destination, days, total_cost FROM bookings WHERE user_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("booking_id"),
                        rs.getString("destination"),
                        rs.getInt("days"),
                        "₹" + rs.getDouble("total_cost")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
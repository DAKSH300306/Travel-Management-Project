import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Register extends JFrame implements ActionListener {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton registerButton;

    public Register() {

        setTitle("Travel Management - Sign Up");
        setSize(350, 250);
        setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(40, 40, 100, 25);
        add(userLabel);

        usernameField = new JTextField();
        usernameField.setBounds(140, 40, 150, 25);
        add(usernameField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(40, 80, 100, 25);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(140, 80, 150, 25);
        add(passwordField);

        registerButton = new JButton("Register");
        registerButton.setBounds(110, 130, 100, 30);
        registerButton.addActionListener(this);
        add(registerButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO users (username, password) VALUES (?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, usernameField.getText());
            pst.setString(2, new String(passwordField.getPassword()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Registration Successful!");
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Username already exists!");
        }
    }
}
package Donor;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import Database.DBConnection;

public class DonorRegistration extends JFrame {

    private JTextField nameField;
    private JTextField ageField;
    private JTextField phoneField;
    private JTextField addressField;

    private JComboBox<String> genderBox;
    private JComboBox<String> bloodBox;

    public DonorRegistration() {

        setTitle("Donor Registration");
        setSize(450, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel(
            "DONOR REGISTRATION",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel panel = new JPanel(
            new GridLayout(7, 2, 10, 15)
        );

        panel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        nameField = new JTextField();
        ageField = new JTextField();
        phoneField = new JTextField();
        addressField = new JTextField();

        genderBox = new JComboBox<>(
            new String[]{"Male", "Female", "Other"}
        );

        bloodBox = new JComboBox<>(
            new String[]{
                "A+", "A-", "B+", "B-",
                "O+", "O-", "AB+", "AB-"
            }
        );

        JButton saveButton = new JButton("Register Donor");

        panel.add(new JLabel("Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Age:"));
        panel.add(ageField);

        panel.add(new JLabel("Gender:"));
        panel.add(genderBox);

        panel.add(new JLabel("Blood Group:"));
        panel.add(bloodBox);

        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);

        panel.add(new JLabel("Address:"));
        panel.add(addressField);

        panel.add(new JLabel(""));
        panel.add(saveButton);

        saveButton.addActionListener(e -> saveDonor());

        add(title, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }

    private void saveDonor() {

        String sql =
            "INSERT INTO donors " +
            "(donor_name, age, gender, blood_group, phone, address) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();

        if (name.isEmpty() || ageText.isEmpty()
                || phone.isEmpty() || address.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields."
            );
            return;
        }

        try {

            int age = Integer.parseInt(ageText);

            if (age < 18 || age > 100) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid age (18-100)."
                );
                return;
            }

            if (!phone.matches("[0-9]{10,15}")) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid phone number."
                );
                return;
            }

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setInt(2, age);
                ps.setString(3, genderBox.getSelectedItem().toString());
                ps.setString(4, bloodBox.getSelectedItem().toString());
                ps.setString(5, phone);
                ps.setString(6, address);

                ps.executeUpdate();

                JOptionPane.showMessageDialog(
                    this, "Donor Registered Successfully!"
                );

                nameField.setText("");
                ageField.setText("");
                phoneField.setText("");
                addressField.setText("");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this, "Age must be a number."
            );

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                this, "Database Error: " + e.getMessage()
            );
        }
    }

    public static void main(String[] args) {
        new DonorRegistration();
    }
}
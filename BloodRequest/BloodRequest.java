package BloodRequest;

import Database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class BloodRequest {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BLOOD REQUEST MANAGEMENT =====");
            System.out.println("1. Add Blood Request");
            System.out.println("2. View Blood Requests");
            System.out.println("3. Update Request Status");
            System.out.println("4. Delete Request");
            System.out.println("5. Back");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addRequest(); break;
                case 2: viewRequests(); break;
                case 3: updateStatus(); break;
                case 4: deleteRequest(); break;
                case 5: return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void addRequest() {

        String sql = "INSERT INTO blood_requests "
                + "(patient_name, contact, hospital, blood_group, "
                + "units_required, urgency, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, 'Pending')";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            sc.nextLine();

            System.out.print("Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Contact: ");
            String contact = sc.nextLine();

            System.out.print("Hospital: ");
            String hospital = sc.nextLine();

            System.out.print("Blood Group: ");
            String group = sc.nextLine().toUpperCase();

            System.out.print("Units Required: ");
            int units = Integer.parseInt(sc.nextLine());

            System.out.print("Urgency (Normal/Urgent/Emergency): ");
            String urgency = sc.nextLine();

            if (name.isBlank() || contact.isBlank()
                    || hospital.isBlank() || units <= 0) {
                System.out.println("Invalid input!");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, contact);
            ps.setString(3, hospital);
            ps.setString(4, group);
            ps.setInt(5, units);
            ps.setString(6, urgency);

            ps.executeUpdate();

            System.out.println("Blood request added successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void viewRequests() {

        String sql = "SELECT * FROM blood_requests";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println("\nRequest ID: " + rs.getInt("id"));
                System.out.println("Patient: " + rs.getString("patient_name"));
                System.out.println("Contact: " + rs.getString("contact"));
                System.out.println("Hospital: " + rs.getString("hospital"));
                System.out.println("Blood Group: " + rs.getString("blood_group"));
                System.out.println("Units: " + rs.getInt("units_required"));
                System.out.println("Urgency: " + rs.getString("urgency"));
                System.out.println("Status: " + rs.getString("status"));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void updateStatus() {

        String sql = "UPDATE blood_requests SET status = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Request ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Status (Pending/Approved/Rejected): ");
            String status = sc.nextLine();

            if (!status.equalsIgnoreCase("Pending")
                    && !status.equalsIgnoreCase("Approved")
                    && !status.equalsIgnoreCase("Rejected")) {
                System.out.println("Invalid status!");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                    ? "Status updated successfully!"
                    : "Request not found!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void deleteRequest() {

        String sql = "DELETE FROM blood_requests WHERE id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Request ID: ");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(rows > 0
                    ? "Request deleted successfully!"
                    : "Request not found!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
package BloodStock;

import Database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class BloodStock {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BLOOD STOCK MANAGEMENT =====");
            System.out.println("1. Add Blood Stock");
            System.out.println("2. View Blood Stock");
            System.out.println("3. Update Blood Stock");
            System.out.println("4. Delete Blood Stock");
            System.out.println("5. Back / Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStock();
                    break;
                case 2:
                    viewStock();
                    break;
                case 3:
                    updateStock();
                    break;
                case 4:
                    deleteStock();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addStock() {

        String sql = "INSERT INTO bloodstock (blood_group, units) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Blood Group (A+, A-, B+, B-, AB+, AB-, O+, O-): ");
            String group = sc.next().toUpperCase();

            System.out.print("Enter Units: ");
            int units = sc.nextInt();

            if (units <= 0) {
                System.out.println("Units must be greater than zero!");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, group);
            ps.setInt(2, units);

            ps.executeUpdate();

            System.out.println("Blood stock added successfully!");

        } catch (SQLException e) {
            System.out.println("Add Error: " + e.getMessage());
        }
    }

    static void viewStock() {

        String sql = "SELECT * FROM bloodstock ORDER BY blood_group";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nID\tBlood Group\tUnits");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + "\t" +
                    rs.getString("blood_group") + "\t\t" +
                    rs.getInt("units")
                );
            }

        } catch (SQLException e) {
            System.out.println("View Error: " + e.getMessage());
        }
    }

    static void updateStock() {

        String sql = "UPDATE bloodstock SET units = ? WHERE blood_group = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Blood Group: ");
            String group = sc.next().toUpperCase();

            System.out.print("Enter New Units: ");
            int units = sc.nextInt();

            if (units < 0) {
                System.out.println("Units cannot be negative!");
                return;
            }

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, units);
            ps.setString(2, group);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Stock updated successfully!");
            else
                System.out.println("Blood group not found!");

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    static void deleteStock() {

        String sql = "DELETE FROM bloodstock WHERE blood_group = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) return;

            System.out.print("Enter Blood Group: ");
            String group = sc.next().toUpperCase();

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, group);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Stock deleted successfully!");
            else
                System.out.println("Blood group not found!");

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }
}
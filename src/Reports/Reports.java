package Reports;

import Database.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class Reports {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("       BLOOD BANK REPORTS");
            System.out.println("================================");
            System.out.println("1. Total Registered Donors");
            System.out.println("2. Blood Stock Report");
            System.out.println("3. Blood Request Report");
            System.out.println("4. Complete Report");
            System.out.println("5. Back to Dashboard");
            System.out.println("================================");

            System.out.print("Enter choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice!");
                continue;
            }

            switch (choice) {

                case 1:
                    totalDonors();
                    break;

                case 2:
                    bloodStockReport();
                    break;

                case 3:
                    requestReport();
                    break;

                case 4:
                    completeReport();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // TOTAL REGISTERED DONORS
    static void totalDonors() {

        String sql = "SELECT COUNT(*) FROM donors";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("\nTotal Registered Donors: "
                        + rs.getInt(1));
            }

        } catch (Exception e) {
            System.out.println("Donor Report Error: " + e.getMessage());
        }
    }

    // BLOOD STOCK REPORT
    static void bloodStockReport() {

        String sql = "SELECT blood_group, units FROM bloodstock "
                   + "ORDER BY blood_group";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n========== BLOOD STOCK REPORT ==========");
            System.out.printf("%-15s %-10s%n", "Blood Group", "Units");

            int total = 0;

            while (rs.next()) {

                String group = rs.getString("blood_group");
                int units = rs.getInt("units");

                System.out.printf("%-15s %-10d%n", group, units);

                total += units;
            }

            System.out.println("----------------------------------------");
            System.out.println("Total Blood Units: " + total);

        } catch (Exception e) {
            System.out.println("Stock Report Error: " + e.getMessage());
        }
    }

    // BLOOD REQUEST REPORT
    static void requestReport() {

        String sql = "SELECT status, COUNT(*) AS total "
                   + "FROM blood_requests GROUP BY status";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n========== REQUEST REPORT ==========");

            int total = 0;

            System.out.println("Pending Requests: 0");
            System.out.println("Approved Requests: 0");
            System.out.println("Rejected Requests: 0");

            while (rs.next()) {

                String status = rs.getString("status");
                int count = rs.getInt("total");

                System.out.println(status + " Requests: " + count);

                total += count;
            }

            System.out.println("------------------------------------");
            System.out.println("Total Requests: " + total);

        } catch (Exception e) {
            System.out.println("Request Report Error: " + e.getMessage());
        }
    }

    // COMPLETE REPORT
    static void completeReport() {

        System.out.println("\n================================");
        System.out.println("   COMPLETE BLOOD BANK REPORT");
        System.out.println("================================");

        totalDonors();
        bloodStockReport();
        requestReport();

        System.out.println("\n===== REPORT COMPLETED =====");
    }
}
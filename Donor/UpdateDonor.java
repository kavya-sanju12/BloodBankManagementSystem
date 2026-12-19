package Donor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import Database.DBConnection;

public class UpdateDonor {

public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    try {
        Connection con = DBConnection.getConnection();

        System.out.print("Enter Donor ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter New Address: ");
        String address = sc.nextLine();

        String sql = "UPDATE donors SET phone=?, address=? WHERE donor_id=?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, phone);
        ps.setString(2, address);
        ps.setInt(3, id);

        int result = ps.executeUpdate();

        if (result > 0) {
            System.out.println("Donor Updated Successfully!");
        } else {
            System.out.println("Donor ID Not Found!");
        }

        con.close();

    } catch (Exception e) {
        System.out.println("Update Error: " + e.getMessage());
    }
}

}
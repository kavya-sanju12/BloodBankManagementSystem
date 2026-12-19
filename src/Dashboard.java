package src;

import java.util.Scanner;

import Donor.DonorRegistration;
import Donor.ViewDonors;
import BloodStock.BloodStock;
import BloodRequest.BloodRequest;
import Reports.Reports;

public class Dashboard {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("     BLOOD BANK MANAGEMENT");
            System.out.println("================================");

            System.out.println("1. Donor Registration");
            System.out.println("2. View Donors");
            System.out.println("3. Blood Stock Management");
            System.out.println("4. Blood Request Management");
            System.out.println("5. Reports");
            System.out.println("6. Exit");

            System.out.println("================================");
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid choice!");
                continue;
            }

            switch (choice) {

                case 1:
                    DonorRegistration.main(new String[]{});
                    break;

                case 2:
                    ViewDonors.main(new String[]{});
                    break;

                case 3:
                    BloodStock.main(new String[]{});
                    break;

                case 4:
                    BloodRequest.main(new String[]{});
                    break;

                case 5:
                    Reports.main(new String[]{});
                    break;

                case 6:
                    System.out.println("Thank you for using Blood Bank Management System!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
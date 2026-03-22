package TravelPin.controller;

import java.util.Scanner;
import TravelPin.service.*;

public class Maincontroller {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        DestinationService destService = new DestinationService();
        ReviewService reviewService = new ReviewService();

        while (true) {
            System.out.println("\n===== 🌍 TravelPin Menu =====");
            System.out.println("1. Add User");
            System.out.println("2. Add Destination");
            System.out.println("3. View Destinations");
            System.out.println("4. Update Destination");
            System.out.println("5. Delete Destination");
            System.out.println("6. Add Review");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    userService.addUser(0, name, email);
                    break;

                case 2:
                    System.out.print("Enter Destination Name: ");
                    String dname = sc.nextLine();

                    System.out.print("Enter Location: ");
                    String loc = sc.nextLine();

                    destService.addDestination(0, dname, loc);
                    break;

                case 3:
                    destService.viewDestinations();
                    break;

                case 4:
                    System.out.print("Enter ID to Update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Location: ");
                    String newLoc = sc.nextLine();

                    destService.updateDestination(uid, newName, newLoc);
                    break;

                case 5:
                    System.out.print("Enter ID to Delete: ");
                    int did = sc.nextInt();

                    destService.deleteDestination(did);
                    break;

                case 6:
                    System.out.print("Enter User ID: ");
                    int userId = sc.nextInt();

                    System.out.print("Enter Destination ID: ");
                    int destId = sc.nextInt();

                    System.out.print("Enter Rating: ");
                    int rating = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Comment: ");
                    String comment = sc.nextLine();

                    reviewService.addReview(userId, destId, rating, comment);
                    break;

                case 7:
                    System.out.println("🙏 Thank you for using TravelPin!");
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice");
            }
        }
    }
}
import java.util.Scanner;

public class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);

    // Login Module
    static boolean login() {
        String validUser = "admin";
        String validPass = "1234";

        System.out.println("===== LOGIN FORM =====");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (username.equals(validUser) && password.equals(validPass)) {
            System.out.println("Login Successful!\n");
            return true;
        } else {
            System.out.println("Invalid Username or Password!");
            return false;
        }
    }

    // Reservation Module
    static void reservation() {
        System.out.println("\n===== RESERVATION FORM =====");

        System.out.print("Enter Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Train Number: ");
        String trainNo = sc.nextLine();

        System.out.print("Enter Train Name: ");
        String trainName = sc.nextLine();

        System.out.print("Enter Class Type (First AC / Second AC / Sleeper): ");
        String classType = sc.nextLine();

        System.out.print("Enter Date of Journey: ");
        String date = sc.nextLine();

        System.out.print("Enter From (Source): ");
        String from = sc.nextLine();

        System.out.print("Enter To (Destination): ");
        String to = sc.nextLine();

        System.out.println("\n===== RESERVATION SUCCESSFUL =====");
        System.out.println("Passenger Name : " + name);
        System.out.println("Train Number   : " + trainNo);
        System.out.println("Train Name     : " + trainName);
        System.out.println("Class Type     : " + classType);
        System.out.println("Journey Date   : " + date);
        System.out.println("From           : " + from);
        System.out.println("To             : " + to);
        System.out.println("PNR Number     : " + (int)(Math.random() * 100000));
    }

    // Cancellation Module
    static void cancellation() {
        System.out.println("\n===== CANCELLATION FORM =====");

        System.out.print("Enter PNR Number: ");
        String pnr = sc.nextLine();

        System.out.println("Ticket with PNR Number " + pnr + " has been cancelled successfully.");
    }

    // Main Method
    public static void main(String[] args) {

        if (login()) {
            int choice;

            do {
                System.out.println("\n===== ONLINE RESERVATION SYSTEM =====");
                System.out.println("1. Reservation");
                System.out.println("2. Cancellation");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        reservation();
                        break;

                    case 2:
                        cancellation();
                        break;

                    case 3:
                        System.out.println("Thank you for using Online Reservation System!");
                        break;

                    default:
                        System.out.println("Invalid Choice! Please try again.");
                }

            } while (choice != 3);

        } else {
            System.out.println("Access Denied!");
        }
1

        sc.close();
    }
}




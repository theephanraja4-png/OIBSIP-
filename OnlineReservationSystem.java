import java.util.Scanner;
public class OnlineReservationSystem
{
    static Scanner sc = new Scanner(System.in);
    static int lastPNR = -1;
    static String lastPassenger = "";
    public static void main(String[] args) 
    {
        System.out.println("=================================");
        System.out.println("  ONLINE RESERVATION SYSTEM");
        System.out.println("=================================");
        login();
    }

    static void login() 
    {
        String correctUser = "admin";
        String correctPass = "1234";
        int attempts = 3;
        while (attempts > 0) 
        {
            System.out.print("Enter Username: ");
            String user = sc.nextLine();
            System.out.print("Enter Password: ");
            String pass = sc.nextLine();
            if (user.equals(correctUser) && pass.equals(correctPass)) 
            {
                System.out.println("\nLogin Successful!");
                menuLoop();
                return;
            } else 
            {
                attempts--;
                System.out.println("Invalid Login. Attempts left: " + attempts);
            }
        }
        System.out.println("Too many failed attempts. Access blocked.");
    }
    static void menuLoop() 
    {
        int choice;
        do 
        {
            System.out.println("\n1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. Exit");
            System.out.print("Choose Option: ");
            choice = sc.nextInt();
            switch (choice) 
            {
                case 1:
                    reservation();
                    break;
                case 2:
                    cancellation();
                    break;
                case 3:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice. Try again.");
            }
        } while (choice != 3);
    }
    static void reservation() 
    {
        sc.nextLine();
        System.out.print("Passenger Name: ");
        String name = sc.nextLine();
        if (name.isEmpty()) 
        {
            System.out.println("Name cannot be empty!");
            return;
        }
        System.out.print("Train Number: ");
        int trainNo = sc.nextInt();
        sc.nextLine();
        String trainName = "Express Train";
        System.out.println("Train Name: " + trainName);
        System.out.print("Class Type: ");
        String classType = sc.nextLine();
        System.out.print("Journey Date: ");
        String date = sc.nextLine();
        System.out.print("From: ");
        String from = sc.nextLine();
        System.out.print("To: ");
        String to = sc.nextLine();
        lastPNR = (int)(Math.random() * 100000);
        lastPassenger = name;
        System.out.println("\nReservation Successful");
        System.out.println("Passenger: " + lastPassenger);
        System.out.println("PNR Number: " + lastPNR);
    }
    static void cancellation() 
    {
        if (lastPNR == -1) 
        {
            System.out.println("No reservation found to cancel.");
            return;
        }
        System.out.print("Enter PNR Number: ");
        int pnr = sc.nextInt();
        if (pnr == lastPNR) 
        {
            System.out.println("PNR Found for Passenger: " + lastPassenger);
            System.out.println("Ticket Cancelled Successfully");
            lastPNR = -1;
            lastPassenger = "";
        } else 
        {
            System.out.println("Invalid PNR Number");
        }
    }
}

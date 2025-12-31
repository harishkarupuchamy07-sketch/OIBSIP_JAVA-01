import java.util.Scanner;

public class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);

    // ================= ANIMATION METHODS =================
    static void delay(int ms) {
        try {
            Thread.sleep(ms);
        } catch (Exception e) {}
    }

    static void loading(String message) {
        System.out.print(message);
        for (int i = 0; i < 5; i++) {
            delay(400);
            System.out.print(".");
        }
        System.out.println();
    }

    static void progressBar() {
        System.out.print("Processing ");
        for (int i = 0; i < 20; i++) {
            delay(100);
            System.out.print("█");
        }
        System.out.println(" Done!");
    }

    // ================= BOOKING =================
    static void bookTicket() {

        System.out.println("\n===== BOOK TICKET =====");

        System.out.print("Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        loading("\nChecking seat availability");
        progressBar();

        loading("Processing payment");
        progressBar();

        loading("Confirming booking");

        int pnr = 100000 + (int)(Math.random() * 900000);

        System.out.println("\n🎟️ TICKET CONFIRMED 🎟️");
        System.out.println("-------------------------");
        System.out.println("Passenger : " + name);
        System.out.println("Age       : " + age);
        System.out.println("Route     : " + from + " → " + to);
        System.out.println("PNR No    : " + pnr);
        System.out.println("-------------------------");
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        System.out.println("=========================================");
        System.out.println("   ONLINE RAILWAY RESERVATION SYSTEM 🚆   ");
        System.out.println("=========================================");

        while (true) {
            System.out.println("\n1. Book Ticket");
            System.out.println("2. Exit");
            System.out.print("Enter Choice: ");

            String choice = sc.nextLine();

            if (choice.equals("1")) {
                bookTicket();
            } else if (choice.equals("2")) {
                loading("Exiting system");
                System.out.println("Thank you for using Railway System 😊");
                break;
            } else {
                System.out.println("❌ Invalid choice, try again");
            }
        }
    }
}

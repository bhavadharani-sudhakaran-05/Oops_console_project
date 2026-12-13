import java.util.*;

class Passenger {
    int passengerId;
    String name;
    int age;
    String gender;
    String berthPreference;
    String ticketType;

    Passenger(int passengerId, String name, int age,
            String gender, String berthPreference,
            String ticketType) {

        this.passengerId = passengerId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.berthPreference = berthPreference;
        this.ticketType = ticketType;
    }

    void display() {
        System.out.println("----------------------------");
        System.out.println("Passenger ID : " + passengerId);
        System.out.println("Name         : " + name);
        System.out.println("Age          : " + age);
        System.out.println("Gender       : " + gender);
        System.out.println("Preference   : " + berthPreference);
        System.out.println("Ticket Type  : " + ticketType);
    }
}

public class RailwayReservation {

    static Scanner sc = new Scanner(System.in);

    static final int CONFIRMED_LIMIT = 63;
    static final int RAC_LIMIT = 18;
    static final int WAITING_LIMIT = 10;

    static ArrayList<Passenger> confirmed = new ArrayList<>();
    static ArrayList<Passenger> rac = new ArrayList<>();
    static ArrayList<Passenger> waiting = new ArrayList<>();

    static int passengerId = 1;

    // BOOK TICKET
    static void bookTicket() {

        String ticketType;

        if (confirmed.size() < CONFIRMED_LIMIT) {
            ticketType = "CONFIRMED";
        } else if (rac.size() < RAC_LIMIT) {
            ticketType = "RAC";
        } else if (waiting.size() < WAITING_LIMIT) {
            ticketType = "WAITING LIST";
        } else {
            System.out.println("\nNo tickets available!");
            return;
        }

        System.out.println("\nEnter Passenger Details");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Gender: ");
        String gender = sc.nextLine();

        System.out.print("Berth Preference: ");
        String preference = sc.nextLine();

        Passenger p = new Passenger(
                passengerId++, name, age,
                gender, preference, ticketType);

        if (ticketType.equals("CONFIRMED")) {
            confirmed.add(p);
        } else if (ticketType.equals("RAC")) {
            rac.add(p);
        } else {
            waiting.add(p);
        }

        System.out.println("\nTicket Booked Successfully!");
        System.out.println("Passenger ID: " + p.passengerId);
        System.out.println("Ticket Type: " + p.ticketType);
    }

    // CANCEL TICKET
    static void cancelTicket() {

        System.out.print("\nEnter Passenger ID to cancel: ");
        int id = sc.nextInt();

        Passenger p = findPassenger(id);

        if (p == null) {
            System.out.println("Passenger not found!");
            return;
        }

        if (confirmed.remove(p)) {

            if (!rac.isEmpty()) {
                Passenger promoted = rac.remove(0);
                promoted.ticketType = "CONFIRMED";
                confirmed.add(promoted);
            }

            if (!waiting.isEmpty() && rac.size() < RAC_LIMIT) {
                Passenger promoted = waiting.remove(0);
                promoted.ticketType = "RAC";
                rac.add(promoted);
            }

        } else if (rac.remove(p)) {

            if (!waiting.isEmpty()) {
                Passenger promoted = waiting.remove(0);
                promoted.ticketType = "RAC";
                rac.add(promoted);
            }

        } else {
            waiting.remove(p);
        }

        System.out.println("Ticket cancelled successfully!");
    }

    // FIND PASSENGER
    static Passenger findPassenger(int id) {

        for (Passenger p : confirmed) {
            if (p.passengerId == id)
                return p;
        }

        for (Passenger p : rac) {
            if (p.passengerId == id)
                return p;
        }

        for (Passenger p : waiting) {
            if (p.passengerId == id)
                return p;
        }

        return null;
    }

    // PRINT BOOKED TICKETS
    static void printBookedTickets() {

        System.out.println("\n========== BOOKED TICKETS ==========");

        System.out.println("\nCONFIRMED TICKETS");
        for (Passenger p : confirmed) {
            p.display();
        }

        System.out.println("\nRAC TICKETS");
        for (Passenger p : rac) {
            p.display();
        }

        System.out.println("\nWAITING LIST TICKETS");
        for (Passenger p : waiting) {
            p.display();
        }

        System.out.println("\n========== BOOKING SUMMARY ==========");
        System.out.println("Confirmed: " + confirmed.size());
        System.out.println("RAC      : " + rac.size());
        System.out.println("Waiting  : " + waiting.size());
        System.out.println("Total    : " +
                (confirmed.size() + rac.size() + waiting.size()));
    }

    // PRINT AVAILABLE TICKETS
    static void printAvailableTickets() {

        System.out.println("\n========== AVAILABLE TICKETS ==========");

        System.out.println("Confirmed Available: " +
                (CONFIRMED_LIMIT - confirmed.size()));

        System.out.println("RAC Available: " +
                (RAC_LIMIT - rac.size()));

        System.out.println("Waiting List Available: " +
                (WAITING_LIMIT - waiting.size()));

        System.out.println("\n========== AVAILABILITY SUMMARY ==========");

        System.out.println("Total Capacity: 91");

        System.out.println("Total Booked: " +
                (confirmed.size() + rac.size() + waiting.size()));

        System.out.println("Total Available: " +
                (CONFIRMED_LIMIT - confirmed.size() +
                        RAC_LIMIT - rac.size() +
                        WAITING_LIMIT - waiting.size()));
    }

    // MAIN MENU
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println(" RAILWAY TICKET RESERVATION SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Print Booked Tickets");
            System.out.println("4. Print Available Tickets");
            System.out.println("5. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    bookTicket();
                    break;

                case 2:
                    cancelTicket();
                    break;

                case 3:
                    printBookedTickets();
                    break;

                case 4:
                    printAvailableTickets();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
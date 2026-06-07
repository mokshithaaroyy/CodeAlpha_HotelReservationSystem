import java.util.ArrayList;
import java.util.Scanner;

class Booking {
    int roomNumber;
    String roomType;
    String customerName;
    boolean paid;

    Booking(int roomNumber, String roomType, String customerName, boolean paid) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.customerName = customerName;
        this.paid = paid;
    }
}

public class HotelReservationSystem {

    static ArrayList<Integer> availableRooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    public static void initializeRooms() {
        availableRooms.add(101); // Standard
        availableRooms.add(102);
        availableRooms.add(201); // Deluxe
        availableRooms.add(202);
        availableRooms.add(301); // Suite
    }

    public static String getRoomType(int roomNumber) {
        if (roomNumber >= 100 && roomNumber < 200)
            return "Standard";
        else if (roomNumber >= 200 && roomNumber < 300)
            return "Deluxe";
        else
            return "Suite";
    }

    public static void viewAvailableRooms() {
        System.out.println("\n===== Available Rooms =====");

        if (availableRooms.isEmpty()) {
            System.out.println("No rooms available.");
            return;
        }

        for (int room : availableRooms) {
            System.out.println("Room " + room + " - " + getRoomType(room));
        }
    }

    public static void bookRoom(Scanner sc) {

        System.out.print("Enter Customer Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        if (!availableRooms.contains(roomNo)) {
            System.out.println("Room not available!");
            return;
        }

        System.out.print("Enter Payment Amount: ₹");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid payment.");
            return;
        }

        String roomType = getRoomType(roomNo);

        bookings.add(new Booking(roomNo, roomType, name, true));
        availableRooms.remove(Integer.valueOf(roomNo));

        System.out.println("\nPayment Successful!");
        System.out.println("Booking Confirmed.");
        System.out.println("Reservation ID: RES" + roomNo);
    }

    public static void cancelBooking(Scanner sc) {

        System.out.print("Enter Room Number to Cancel: ");
        int roomNo = sc.nextInt();

        for (Booking booking : bookings) {
            if (booking.roomNumber == roomNo) {

                bookings.remove(booking);
                availableRooms.add(roomNo);

                System.out.println("Booking Cancelled Successfully.");
                return;
            }
        }

        System.out.println("Booking Not Found.");
    }

    public static void viewBookings() {

        System.out.println("\n===== Booking Details =====");

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {

            System.out.println("---------------------------");
            System.out.println("Customer Name : " + booking.customerName);
            System.out.println("Room Number   : " + booking.roomNumber);
            System.out.println("Room Type     : " + booking.roomType);
            System.out.println("Payment Status: Paid");
            System.out.println("Reservation ID: RES" + booking.roomNumber);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        initializeRooms();

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewAvailableRooms();
                    break;

                case 2:
                    bookRoom(sc);
                    break;

                case 3:
                    cancelBooking(sc);
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
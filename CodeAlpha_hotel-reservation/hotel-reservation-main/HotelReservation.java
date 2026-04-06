import java.util.*;
import java.io.*;

// Room class
class Room {

    int number;
    String category;
    double price;
    boolean available;

    Room(int number, String category, double price) {

        this.number = number;
        this.category = category;
        this.price = price;
        this.available = true;

    }

}

// Reservation class
class Reservation {

    int id;
    String name;
    String phone;
    Room room;

    Reservation(int id, String name, String phone, Room room) {

        this.id = id;
        this.name = name;
        this.phone = phone;
        this.room = room;

    }

}

// Main class
public class HotelReservation {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> bookings = new ArrayList<>();

    static int idCounter = 1;

    // add rooms
    static void addRooms() {

        rooms.add(new Room(101,"Standard",2000));
        rooms.add(new Room(102,"Standard",2000));

        rooms.add(new Room(201,"Deluxe",3500));
        rooms.add(new Room(202,"Deluxe",3500));

        rooms.add(new Room(301,"Suite",5000));

    }

    // search rooms
    static void searchRoom(String category) {

        System.out.println("\n---------------------------------");
        System.out.println("     AVAILABLE " + category.toUpperCase() + " ROOMS");
        System.out.println("---------------------------------");

        System.out.printf("%-10s %-15s %-10s\n",
                "Room No", "Category", "Price");

        System.out.println("---------------------------------");

        for(Room r : rooms) {

            if(r.category.equalsIgnoreCase(category) && r.available) {

                System.out.printf("%-10d %-15s ₹%-10.2f\n",
                        r.number, r.category, r.price);

            }

        }

    }

    // book room
    static void bookRoom(String name,String phone,int roomNo) {

        for(Room r : rooms) {

            if(r.number == roomNo && r.available) {

                System.out.println("\nProcessing payment...");
                System.out.println("Payment of ₹" + r.price + " successful");

                Reservation res =
                new Reservation(idCounter++,name,phone,r);

                bookings.add(res);

                r.available = false;

                saveToFile();

                System.out.println("\n=========== BOOKING CONFIRMED ===========");

                System.out.println("Reservation ID : " + res.id);
                System.out.println("Customer Name  : " + res.name);
                System.out.println("Phone Number   : " + res.phone);
                System.out.println("Room Number    : " + r.number);
                System.out.println("Room Category  : " + r.category);
                System.out.println("Amount Paid    : ₹" + r.price);

                System.out.println("=========================================");

                return;

            }

        }

        System.out.println("\nRoom not available");

    }

    // cancel booking
    static void cancelBooking(int id) {

        for(Reservation r : bookings) {

            if(r.id == id) {

                r.room.available = true;

                bookings.remove(r);

                saveToFile();

                System.out.println("\nBooking Cancelled Successfully!");

                return;

            }

        }

        System.out.println("\nReservation ID not found");

    }

    // view bookings
    static void viewBookings() {

        System.out.println("\n=================================");
        System.out.println("         BOOKING DETAILS");
        System.out.println("=================================");

        System.out.printf("%-5s %-12s %-12s %-10s %-10s\n",
                "ID","Name","Phone","Room","Category");

        System.out.println("------------------------------------------------");

        for(Reservation r : bookings) {

            System.out.printf("%-5d %-12s %-12s %-10d %-10s\n",

                    r.id,
                    r.name,
                    r.phone,
                    r.room.number,
                    r.room.category

            );

        }

    }

    // save file
    static void saveToFile() {

        try {

            PrintWriter writer =
            new PrintWriter("bookings.txt");

            for(Reservation r : bookings) {

                writer.println(

                r.id + "," +
                r.name + "," +
                r.phone + "," +
                r.room.number + "," +
                r.room.category

                );

            }

            writer.close();

        }

        catch(Exception e) {

            System.out.println("File error");

        }

    }

    // main menu
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        addRooms();

        while(true) {

            System.out.println("\n=================================");
            System.out.println("     HOTEL RESERVATION SYSTEM");
            System.out.println("=================================");

            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("\nEnter choice: ");

            int choice = sc.nextInt();

            if(choice == 1) {

                System.out.print("\nEnter category (Standard/Deluxe/Suite): ");

                String cat = sc.next();

                searchRoom(cat);

            }

            else if(choice == 2) {

                System.out.print("\nEnter Name: ");

                String name = sc.next();

                System.out.print("Enter Phone: ");

                String phone = sc.next();

                System.out.print("Enter Room Number: ");

                int room = sc.nextInt();

                bookRoom(name,phone,room);

            }

            else if(choice == 3) {

                System.out.print("\nEnter Reservation ID: ");

                int id = sc.nextInt();

                cancelBooking(id);

            }

            else if(choice == 4) {

                viewBookings();

            }

            else if(choice == 5) {

                System.out.println("\nThank you for using system!");

                System.exit(0);

            }

        }

    }

}
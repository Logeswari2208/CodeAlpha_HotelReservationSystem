import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

class Room {

    int roomNumber;
    String category;
    double price;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
    }
}

class Booking {

    String bookingId;
    String customerName;
    int roomNumber;
    String category;
    double amount;

    Booking(String bookingId, String customerName,
            int roomNumber, String category, double amount) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.amount = amount;
    }

    public String toString() {

        return "Booking ID: " + bookingId +
               "\nReservation Name: " + customerName +
               "\nRoom Number: " + roomNumber +
               "\nRoom Category: " + category +
               "\nPayment Amount: Rs." + amount;
    }
}

public class HotelReservation extends JFrame {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    JTextArea displayArea;

    String fileName = "aurevia_bookings.txt";

    public HotelReservation() {

        setTitle("Aurevia Grand Hotel");
        setSize(750, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Room Details

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));

        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));

        rooms.add(new Room(301, "Suite", 4000));
        rooms.add(new Room(302, "Suite", 4000));

        loadBookings();

        // Hotel Heading

        JLabel heading = new JLabel(
            "AUREVIA GRAND HOTEL",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(Color.WHITE);
        heading.setBackground(new Color(20, 40, 90));
        heading.setOpaque(true);
        heading.setPreferredSize(new Dimension(750, 75));

        // Display Area

        displayArea = new JTextArea();
        displayArea.setFont(new Font("Arial", Font.PLAIN, 15));
        displayArea.setEditable(false);
        displayArea.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(displayArea);

        // Buttons

        JButton homeButton = new JButton("Home");
        JButton roomButton = new JButton("View All Rooms");
        JButton searchButton = new JButton("Search Rooms");
        JButton bookButton = new JButton("New Reservation");
        JButton cancelButton = new JButton("Cancel Reservation");
        JButton viewButton = new JButton("View Reservations");
        JButton exitButton = new JButton("Exit");

        JPanel buttonPanel = new JPanel(
            new GridLayout(7, 1, 8, 8)
        );

        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 10, 15, 10)
        );

        buttonPanel.add(homeButton);
        buttonPanel.add(roomButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(bookButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(exitButton);

        add(heading, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.EAST);

        // Button Actions

        homeButton.addActionListener(e -> showWelcome());

        roomButton.addActionListener(e -> viewAllRooms());

        searchButton.addActionListener(e -> searchRooms());

        bookButton.addActionListener(e -> bookRoom());

        cancelButton.addActionListener(e -> cancelBooking());

        viewButton.addActionListener(e -> viewBookings());

        exitButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Thank you for visiting Aurevia Grand Hotel!\nExit now?",
                "Exit Confirmation",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                saveBookings();
                dispose();
            }
        });

        showWelcome();

        setVisible(true);
    }

    // Welcome Screen

    void showWelcome() {

        displayArea.setText(
            "================================================\n" +
            "          WELCOME TO AUREVIA GRAND HOTEL\n" +
            "================================================\n\n" +

            "Experience Comfort. Enjoy Every Moment.\n\n" +

            "Welcome to Aurevia Grand Hotel!\n\n" +

            "We provide a comfortable and pleasant stay\n" +
            "with quality rooms at affordable prices.\n\n" +

            "OUR ROOM COLLECTION\n\n" +

            "1. Standard Room  - Rs.1500\n" +
            "2. Deluxe Room    - Rs.2500\n" +
            "3. Suite Room     - Rs.4000\n\n" +

            "OUR SERVICES\n\n" +

            "* Room Search and Availability\n" +
            "* Easy Room Reservations\n" +
            "* Secure Booking Records\n" +
            "* Booking Cancellation\n" +
            "* Reservation History\n\n" +

            "Thank you for choosing Aurevia Grand Hotel!\n\n" +

            "Your Comfort, Our Priority.\n\n" +

            "Select a service from the right side."
        );
    }

    // View All Rooms

    void viewAllRooms() {

        displayArea.setText(
            "AUREVIA GRAND HOTEL\n" +
            "ALL ROOM DETAILS\n\n"
        );

        for (Room room : rooms) {

            String status = isBooked(room.roomNumber)
                    ? "BOOKED"
                    : "AVAILABLE";

            displayArea.append(
                "Room Number: " + room.roomNumber +
                "\nCategory: " + room.category +
                "\nPrice: Rs." + room.price +
                "\nStatus: " + status +
                "\n--------------------------------\n"
            );
        }
    }

    // Search Rooms

    void searchRooms() {

        String[] categories = {
            "Standard", "Deluxe", "Suite"
        };

        String category = (String) JOptionPane.showInputDialog(
            this,
            "Choose Your Room Category:",
            "Room Search",
            JOptionPane.QUESTION_MESSAGE,
            null,
            categories,
            categories[0]
        );

        if (category == null) return;

        displayArea.setText("AVAILABLE ROOMS\n\n");

        boolean found = false;

        for (Room room : rooms) {

            if (room.category.equals(category) &&
                !isBooked(room.roomNumber)) {

                displayArea.append(
                    "Room Number: " + room.roomNumber +
                    "\nCategory: " + room.category +
                    "\nPrice: Rs." + room.price +
                    "\n\n"
                );

                found = true;
            }
        }

        if (!found) {

            displayArea.setText(
                "Sorry! No rooms are currently available."
            );
        }
    }

    // Check Room Availability

    boolean isBooked(int roomNumber) {

        for (Booking booking : bookings) {

            if (booking.roomNumber == roomNumber) {
                return true;
            }
        }

        return false;
    }

    // New Reservation

    void bookRoom() {

        String name = JOptionPane.showInputDialog(
            this,
            "Enter Customer Reservation Name:"
        );

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        String[] categories = {
            "Standard", "Deluxe", "Suite"
        };

        String category = (String) JOptionPane.showInputDialog(
            this,
            "Select Your Room:",
            "Room Selection",
            JOptionPane.QUESTION_MESSAGE,
            null,
            categories,
            categories[0]
        );

        if (category == null) return;

        Room selectedRoom = null;

        for (Room room : rooms) {

            if (room.category.equals(category) &&
                !isBooked(room.roomNumber)) {

                selectedRoom = room;
                break;
            }
        }

        if (selectedRoom == null) {

            JOptionPane.showMessageDialog(
                this,
                "No rooms available in this category!"
            );

            return;
        }

        int payment = JOptionPane.showConfirmDialog(
            this,

            "AUREVIA GRAND HOTEL\n\n" +
            "Reservation Name: " + name +
            "\nRoom Number: " + selectedRoom.roomNumber +
            "\nRoom Category: " + selectedRoom.category +
            "\nTotal Amount: Rs." + selectedRoom.price +
            "\n\nConfirm Your Booking?",

            "Booking Confirmation",

            JOptionPane.YES_NO_OPTION
        );

        if (payment != JOptionPane.YES_OPTION) return;

        String id = "AGH" + System.currentTimeMillis();

        Booking booking = new Booking(
            id,
            name.trim(),
            selectedRoom.roomNumber,
            selectedRoom.category,
            selectedRoom.price
        );

        bookings.add(booking);

        saveBookings();

        JOptionPane.showMessageDialog(
            this,

            "RESERVATION SUCCESSFUL!\n\n" +
            "Thank you for choosing Aurevia Grand Hotel.\n\n" +
            booking
        );

        viewBookings();
    }

    // Cancel Reservation

    void cancelBooking() {

        String id = JOptionPane.showInputDialog(
            this,
            "Enter Your Booking ID:"
        );

        if (id == null || id.trim().isEmpty()) return;

        Iterator<Booking> iterator = bookings.iterator();

        while (iterator.hasNext()) {

            Booking booking = iterator.next();

            if (booking.bookingId.equalsIgnoreCase(id.trim())) {

                iterator.remove();

                saveBookings();

                JOptionPane.showMessageDialog(
                    this,
                    "Your reservation has been cancelled successfully!"
                );

                viewAllRooms();

                return;
            }
        }

        JOptionPane.showMessageDialog(
            this,
            "Booking ID Not Found!"
        );
    }

    // View Reservations

    void viewBookings() {

        displayArea.setText(
            "AUREVIA GRAND HOTEL\n" +
            "RESERVATION HISTORY\n\n"
        );

        if (bookings.isEmpty()) {

            displayArea.append("No reservations available.");

            return;
        }

        for (Booking booking : bookings) {

            displayArea.append(
                booking.toString() +
                "\n--------------------------------\n"
            );
        }
    }

    // Save Booking Details

    void saveBookings() {

        try (PrintWriter writer =
             new PrintWriter(new FileWriter(fileName))) {

            for (Booking booking : bookings) {

                writer.println(
                    booking.bookingId + "|" +
                    booking.customerName + "|" +
                    booking.roomNumber + "|" +
                    booking.category + "|" +
                    booking.amount
                );
            }

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error saving reservation details."
            );
        }
    }

    // Load Booking Details

    void loadBookings() {

        File file = new File(fileName);

        if (!file.exists()) return;

        try (BufferedReader reader =
             new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 5) {

                    Booking booking = new Booking(
                        data[0],
                        data[1],
                        Integer.parseInt(data[2]),
                        data[3],
                        Double.parseDouble(data[4])
                    );

                    bookings.add(booking);
                }
            }

        } catch (IOException | NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Error loading reservation details."
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new HotelReservation();
        });
    }
}
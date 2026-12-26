//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        customerDao dao = new customerDao();
        BookingDao bdao = new BookingDao();
        roomdao rdao = new roomdao();

        while (true) {
            System.out.println("\n======= HOTEL MANAGEMENT SYSTEM =======");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("5. View All Rooms");
            System.out.println("6. View Available Rooms");
            System.out.println("7. Book Room");
            System.out.println("8. View Bookings");
            System.out.println("9. Cancel Booking");
            System.out.println("10. Calculate Bill");
            System.out.println("11. Exit");
            System.out.print("Enter Your Choice: ");
            if (!sc.hasNextInt()) {
                System.out.println("Please Enter a Valid Number");
                sc.nextLine();
                continue;
            }
            int choice = sc.nextInt();
            sc.nextLine();
            try {
                switch (choice) {
                    case 1: {
                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Phone Number: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter Address: ");
                        String address = sc.nextLine();

                        System.out.print("Enter Aadhaar Number: ");
                        String adhar = sc.nextLine();
                        if (name.trim().isEmpty()) {
                            System.out.println("Name Cannot Be Empty");
                            break;
                        }

                        if (address.trim().isEmpty()) {
                            System.out.println("Address Cannot Be Empty");
                            break;
                        }
                        if (!phone.matches("[0-9]{10}")) {
                            System.out.println("Invalid Phone Number");
                            break;
                        }

                        if (!adhar.matches("[0-9]{12}")) {
                            System.out.println("Invalid Aadhaar Number");
                            break;
                        }

                        customer newCustomer = new customer(
                                name, phone, address, adhar
                        );

                        dao.addCustomer(newCustomer);
                        break;
                    }
                    case 2:
                        dao.viewCustomer();
                        break;
                    case 3: {
                        System.out.print("Enter Customer ID: ");
                        int customerId = sc.nextInt();
                        sc.nextLine();
                        if (customerId <= 0) {
                            System.out.println("Invalid Customer ID");
                            break;
                        }
                        System.out.print("Enter New Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter New Phone Number: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter New Address: ");
                        String address = sc.nextLine();

                        System.out.print("Enter Aadhaar Number: ");
                        String adhar = sc.nextLine();
                        if (name.trim().isEmpty()) {
                            System.out.println("Name Cannot Be Empty");
                            break;
                        }

                        if (address.trim().isEmpty()) {
                            System.out.println("Address Cannot Be Empty");
                            break;
                        }
                        if (!phone.matches("[0-9]{10}")) {
                            System.out.println("Invalid Phone Number");
                            break;
                        }

                        if (!adhar.matches("[0-9]{12}")) {
                            System.out.println("Invalid Aadhaar Number");
                            break;
                        }

                        customer updatedCustomer = new customer(
                                customerId, name, phone, address, adhar
                        );

                        dao.updateCustomer(updatedCustomer);
                        break;
                    }
                    case 4: {
                        System.out.print("Enter Customer ID: ");
                        int customerId = sc.nextInt();
                        sc.nextLine();
                        if (customerId <= 0) {
                            System.out.println("Invalid Customer ID");
                            break;
                        }
                        dao.deleteCustomer(customerId);
                        break;
                    }
                    case 5:
                        rdao.viewRoom();
                        break;
                    case 6: {
                        System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
                        String checkIn = sc.nextLine();

                        System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
                        String checkOut = sc.nextLine();

                        try {
                            java.time.LocalDate in = java.time.LocalDate.parse(checkIn);
                            java.time.LocalDate out = java.time.LocalDate.parse(checkOut);

                            if (in.isBefore(java.time.LocalDate.now())) {
                                System.out.println("Check-in Date Cannot Be in the Past");
                                break;
                            }

                            if (!out.isAfter(in)) {
                                System.out.println("Invalid Check-out Date");
                                break;
                            }

                            rdao.viewAvailableRoomsByDate(checkIn, checkOut);

                        } catch (java.time.format.DateTimeParseException e) {
                            System.out.println("Invalid Date Format");
                        }

                        break;
                    }

                    case 7: {
                        System.out.print("Enter Customer ID: ");
                        int customerId = sc.nextInt();

                        System.out.print("Enter Room ID: ");
                        int roomId = sc.nextInt();
                        sc.nextLine();
                        if (customerId <= 0 || roomId <= 0) {
                            System.out.println("Invalid Customer or Room ID");
                            break;
                        }
                        System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
                        String checkIn = sc.nextLine();

                        System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
                        String checkOut = sc.nextLine();

                        Booking newBooking = new Booking(
                                customerId, roomId, checkIn, checkOut
                        );

                        bdao.addBooking(newBooking);
                        break;
                    }
                    case 8:
                        bdao.viewBooking();
                        break;
                    case 9: {
                        System.out.print("Enter Booking ID: ");
                        int bookingId = sc.nextInt();
                        sc.nextLine();
                        if (bookingId <= 0) {
                            System.out.println("Invalid Booking ID");
                            break;
                        }

                        bdao.cancelBooking(bookingId);
                        break;
                    }

                    case 10: {
                        System.out.print("Enter Booking ID: ");
                        int bookingId = sc.nextInt();
                        sc.nextLine();
                        if (bookingId <= 0) {
                            System.out.println("Invalid Booking ID");
                            break;
                        }
                        bdao.calculateBill(bookingId);
                        break;
                    }
                    case 11:
                        System.out.println("Thank You!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Option Not Available Yet");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Please Enter a Valid Numeric ID");
                sc.nextLine();
            }
        }
    }
}
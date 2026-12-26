import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
public class BookingDao {

    public void addBooking(Booking b) {
        try {
            LocalDate checkIn = LocalDate.parse(b.getCheckIn());
            LocalDate checkOut = LocalDate.parse(b.getCheckOut());

            if (checkIn.isBefore(LocalDate.now())) {
                System.out.println("Check-in date cannot be in the past");
                return;
            }

            if (!checkOut.isAfter(checkIn)) {
                System.out.println("Invalid Check-out Date");
                return;
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid Date Format");
            return;
        }
        if (!isRoomAvailable(b.getRoomId(),
                b.getCheckIn(), b.getCheckOut())) {

            System.out.println("Room is unavailable or availability check failed");
            return;
        }
        try (Connection con = DBConnection.getConnection()) {
            String query =
                    "INSERT INTO booking(customer_id, room_id, check_in, check_out) VALUES (?, ?, ?, ?)";
            PreparedStatement ps =
                    con.prepareStatement(query);
            ps.setInt(1, b.getCustomerId());
            ps.setInt(2, b.getRoomId());
            ps.setString(3, b.getCheckIn());
            ps.setString(4, b.getCheckOut());
            int rows = ps.executeUpdate();
            if(rows > 0){
                System.out.println("Booking Added Successfully");
            }else{
                System.out.println("Booking Failed");
            }

            ps.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void viewBooking() {
        try (Connection con = DBConnection.getConnection()) {

            String query = "SELECT * FROM booking";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                System.out.println(
                        rs.getInt("booking_id") + " " +
                                rs.getInt("customer_id") + " " +
                                rs.getInt("room_id") + " " +
                                rs.getString("check_in") + " " +
                                rs.getString("check_out")
                );
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public boolean isRoomAvailable(int roomId,
                                   String checkIn,
                                   String checkOut) {

        String query = "SELECT COUNT(*) FROM booking " +
                "WHERE room_id = ? " +
                "AND check_in < ? AND check_out > ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, roomId);
            ps.setString(2, checkOut);
            ps.setString(3, checkIn);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) == 0;
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return false;
    }
    public void cancelBooking(int bookingId) {

        String query = "DELETE FROM booking WHERE booking_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookingId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Booking Cancelled Successfully");
            } else {
                System.out.println("Booking Not Found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void calculateBill(int bookingId) {

        String query = "SELECT r.price, " +
                "DATEDIFF(b.check_out, b.check_in) AS days " +
                "FROM booking b JOIN room r " +
                "ON b.room_id = r.room_id " +
                "WHERE b.booking_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookingId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    int price = rs.getInt("price");
                    int days = rs.getInt("days");

                    if (days <= 0) {
                        System.out.println("Invalid Stay Duration");
                        return;
                    }

                    long total = (long) price * days;
                    int discount;

                    if (days >= 15) {
                        discount = 15;
                    } else if (days >= 7) {
                        discount = 10;
                    } else if (days >= 3) {
                        discount = 5;
                    } else {
                        discount = 0;
                    }

                    double discountAmount = total * discount / 100.0;
                    double finalBill = total - discountAmount;

                    System.out.println("----- HOTEL BILL -----");
                    System.out.println("Booking ID: " + bookingId);
                    System.out.println("Room Price: Rs. " + price);
                    System.out.println("Total Days: " + days);
                    System.out.println("Total Bill: Rs. " + total);
                    System.out.println("Discount: " + discount + "%");
                    System.out.printf("Discount Amount: Rs. %.2f%n", discountAmount);
                    System.out.printf("Final Bill: Rs. %.2f%n", finalBill);
                    System.out.println("----------------------");

                } else {
                    System.out.println("Booking Not Found");
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

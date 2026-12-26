import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class roomdao {

    public void viewRoom() {

        String query = "SELECT * FROM room";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("----- All Rooms -----");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("room_id") + " | " +
                                rs.getString("room_type") + " | " +
                                rs.getInt("price") + " | " +
                                rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewAvailableRooms() {

        String query = "SELECT * FROM room WHERE status = 'Available'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("----- Available Rooms -----");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("room_id") + " | " +
                                rs.getString("room_type") + " | " +
                                rs.getInt("price") + " | " +
                                rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void viewAvailableRoomsByDate(String checkIn, String checkOut) {

        String query = "SELECT * FROM room r " +
                "WHERE r.status = 'Available' " +
                "AND NOT EXISTS (SELECT 1 FROM booking b " +
                "WHERE b.room_id = r.room_id " +
                "AND b.check_in < ? AND b.check_out > ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, checkOut);
            ps.setString(2, checkIn);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                        rs.getInt("room_id") + " | " +
                                rs.getString("room_type") + " | " +
                                rs.getInt("price") + " | " +
                                rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No Rooms Available");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
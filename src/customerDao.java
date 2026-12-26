import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class customerDao {
    public void addCustomer(customer c) {
        try (Connection con = DBConnection.getConnection()) {

            String query =
                    "INSERT INTO customer(name, phone, address, adhar) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());
            ps.setString(3, c.getAddress());
            ps.setString(4, c.getAdhar());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Added Successfully");
            } else {
                System.out.println("Customer Not Added");
            }

            ps.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewCustomer() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM customer";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getString("phone") + " " +
                                rs.getString("address") + " " +
                                rs.getString("adhar")
                );
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteCustomer(int id) {
        try (Connection con = DBConnection.getConnection()) {

            String query = "DELETE FROM customer WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Deleted Successfully");
            } else {
                System.out.println("Customer Not Found");
            }

            ps.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateCustomer(customer c) {

        try (Connection con = DBConnection.getConnection()) {

            String query =
                    "UPDATE customer SET name=?,phone=?,address=?, adhar=?  WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);
            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());
            ps.setString(3, c.getAddress());
            ps.setString(4, c.getAdhar());
            ps.setInt(5, c.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer Updated Successfully");
            } else {
                System.out.println("Customer Not Found");
            }

            ps.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}


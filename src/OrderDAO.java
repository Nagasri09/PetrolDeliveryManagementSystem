import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class OrderDAO {

    public void addOrder(String fuelType,
                         int quantity,
                         String location) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO orders(fuel_type,quantity,location,status) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, fuelType);
            ps.setInt(2, quantity);
            ps.setString(3, location);
            ps.setString(4, "Pending");

            ps.executeUpdate();

            System.out.println("Order Saved To Database");

        } catch(Exception e) {

            System.out.println(e);
        }
    }
    public void viewOrders() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM orders";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n----- Orders -----");

            while (rs.next()) {

                System.out.println("Order ID : " + rs.getInt("order_id"));
                System.out.println("Fuel Type: " + rs.getString("fuel_type"));
                System.out.println("Quantity : " + rs.getInt("quantity"));
                System.out.println("Location : " + rs.getString("location"));
                System.out.println("Status   : " + rs.getString("status"));
                System.out.println("-------------------------");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void updateOrderStatus(int orderId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "UPDATE orders SET status=? WHERE order_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Delivered");
            ps.setInt(2, orderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Order Status Updated Successfully");
            } else {
                System.out.println("Order Not Found");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public void deleteOrder(int orderId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM orders WHERE order_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Order Deleted Successfully");
            } else {
                System.out.println("Order Not Found");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
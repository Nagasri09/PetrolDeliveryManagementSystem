import java.util.Scanner;
import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("Database Connected Successfully");
        } else {
            System.out.println("Database Connection Failed");
            return;
        }

        Scanner sc = new Scanner(System.in);
        OrderDAO dao = new OrderDAO();

        while (true) {

            System.out.println("\n===== PETROL DELIVERY SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Place Order");
            System.out.println("4. View Orders");
            System.out.println("5. Update Order Status");
            System.out.println("6. Delete Order");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    UserDAO registerDAO = new UserDAO();
                    registerDAO.registerUser(name, email, password);

                    break;

                case 2:
                    System.out.print("Enter Email: ");
                    String loginemail = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String loginpassword = sc.nextLine();

                    UserDAO loginDAO = new UserDAO();

                    if(loginDAO.loginUser(loginemail, loginpassword)) {
                        System.out.println("Login Successful");
                    }
                    else {
                        System.out.println("Invalid Email or Password");
                    }
                    break;

                case 3:

                    System.out.print("Enter Fuel Type: ");
                    String fuelType = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Delivery Location: ");
                    String location = sc.nextLine();

                    dao.addOrder(fuelType, quantity, location);

                    break;

                case 4:
                    OrderDAO orderDAO = new OrderDAO();
                    orderDAO.viewOrders();
                    break;
                case 5:

                    System.out.print("Enter Order ID: ");
                    int orderId = sc.nextInt();

                    dao.updateOrderStatus(orderId);

                    break;
                case 6:

                    System.out.print("Enter Order ID: ");
                    int deleteorderId = sc.nextInt();

                    dao.deleteOrder(deleteorderId);

                    break;
                case 7:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
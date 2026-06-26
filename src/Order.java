public class Order {

    String fuelType;
    int quantity;
    String location;
    String status;

    public Order(String fuelType, int quantity, String location) {
        this.fuelType = fuelType;
        this.quantity = quantity;
        this.location = location;
        this.status = "Pending";
    }
}

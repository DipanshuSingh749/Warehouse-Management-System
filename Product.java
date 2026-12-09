
package ojtcode;

public class Product {

    private int productId;
    private String productName;
    private String category;
    private int quantity;
    private double price;
    private int locationId;

    // Constructor
    public Product(int productId, String productName,
                   String category, int quantity, double price) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.price = price;
        this.locationId = -1;
    }

    // Getters
    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public int getLocationId() {
        return locationId;
    }

    // Setters
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setLocationId(int locationId) {
        this.locationId = locationId;
    }

    // Display product details
    public void displayProduct() {

        System.out.println("\nProduct ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Category: " + category);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: Rs. " + price);

        if (locationId == -1) {
            System.out.println("Warehouse Location: Not Assigned");
        } else {
            System.out.println("Warehouse Location ID: " + locationId);
        }

        System.out.println("--------------------------------");
    }
}

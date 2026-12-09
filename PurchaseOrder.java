
package ojtcode;

public class PurchaseOrder {

    private int orderId;
    private int productId;
    private int supplierId;
    private int quantity;
    private double totalCost;
    private String status;

    public PurchaseOrder(int orderId, int productId,
                         int supplierId, int quantity,
                         double totalCost) {

        this.orderId = orderId;
        this.productId = productId;
        this.supplierId = supplierId;
        this.quantity = quantity;
        this.totalCost = totalCost;
        this.status = "Pending";
    }

    public int getOrderId() {
        return orderId;
    }

    public int getProductId() {
        return productId;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayOrder() {

        System.out.println("\nOrder ID: " + orderId);
        System.out.println("Product ID: " + productId);
        System.out.println("Supplier ID: " + supplierId);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: Rs. " + totalCost);
        System.out.println("Status: " + status);

        System.out.println("--------------------------------");
    }
}

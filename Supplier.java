
package ojtcode;

public class Supplier {

    private int supplierId;
    private String supplierName;
    private String contact;
    private String email;

    public Supplier(int supplierId, String supplierName,
                    String contact, String email) {

        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.contact = contact;
        this.email = email;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getContact() {
        return contact;
    }

    public String getEmail() {
        return email;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void displaySupplier() {

        System.out.println("\nSupplier ID: " + supplierId);
        System.out.println("Supplier Name: " + supplierName);
        System.out.println("Contact: " + contact);
        System.out.println("Email: " + email);

        System.out.println("--------------------------------");
    }
}

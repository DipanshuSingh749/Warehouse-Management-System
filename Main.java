package ojtcode;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Product> products = new ArrayList<>();
    static ArrayList<WarehouseLocation> locations = new ArrayList<>();
    static ArrayList<Supplier> suppliers = new ArrayList<>();
    static ArrayList<PurchaseOrder> orders = new ArrayList<>();

    // =========================================
    // INPUT METHODS
    // =========================================

    public static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                int value = Integer.parseInt(sc.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number!");
            }
        }
    }

    public static double readDouble(String message) {

        while (true) {
            System.out.print(message);

            try {
                double value = Double.parseDouble(sc.nextLine());

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Please enter a valid amount!");

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount!");
            }
        }
    }

    public static String readString(String message) {

        System.out.print(message);
        return sc.nextLine();
    }

    // =========================================
    // SEARCH METHODS
    // =========================================

    public static Product findProduct(int id) {

        for (Product p : products) {
            if (p.getProductId() == id) {
                return p;
            }
        }

        return null;
    }

    public static WarehouseLocation findLocation(int id) {

        for (WarehouseLocation l : locations) {
            if (l.getLocationId() == id) {
                return l;
            }
        }

        return null;
    }

    public static Supplier findSupplier(int id) {

        for (Supplier s : suppliers) {
            if (s.getSupplierId() == id) {
                return s;
            }
        }

        return null;
    }

    public static PurchaseOrder findOrder(int id) {

        for (PurchaseOrder o : orders) {
            if (o.getOrderId() == id) {
                return o;
            }
        }

        return null;
    }

    // =========================================
    // 1. PRODUCT MANAGEMENT
    // =========================================

    public static void addProduct() {

        int id = readInt("Enter Product ID: ");

        if (findProduct(id) != null) {
            System.out.println("Product ID already exists!");
            return;
        }

        String name = readString("Enter Product Name: ");
        String category = readString("Enter Category: ");

        int quantity = readInt("Enter Initial Quantity: ");
        double price = readDouble("Enter Product Price: ");

        if (quantity < 0 || price < 0) {
            System.out.println("Quantity and price cannot be negative!");
            return;
        }

        Product p = new Product(id, name, category, quantity, price);

        products.add(p);

        System.out.println("Product added successfully!");
    }

    public static void viewProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        System.out.println("\n========== PRODUCT LIST ==========");

        for (Product p : products) {
            p.displayProduct();
        }
    }

    public static void searchProduct() {

        int id = readInt("Enter Product ID: ");

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
        } else {
            p.displayProduct();
        }
    }

    public static void updateProduct() {

        int id = readInt("Enter Product ID: ");

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        String name = readString("Enter New Product Name: ");
        String category = readString("Enter New Category: ");
        double price = readDouble("Enter New Price: ");

        if (price < 0) {
            System.out.println("Price cannot be negative!");
            return;
        }

        p.setProductName(name);
        p.setCategory(category);
        p.setPrice(price);

        System.out.println("Product updated successfully!");
    }

    public static void deleteProduct() {

        int id = readInt("Enter Product ID: ");

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        for (PurchaseOrder o : orders) {
            if (o.getProductId() == id) {
                System.out.println("Cannot delete this product because it has purchase orders!");
                return;
            }
        }

        products.remove(p);

        System.out.println("Product deleted successfully!");
    }

    public static void productMenu() {

        int choice;

        do {
            System.out.println("\n========== PRODUCT MANAGEMENT ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addProduct();
                    break;
                case 2:
                    viewProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateProduct();
                    break;
                case 5:
                    deleteProduct();
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // =========================================
    // 2. INVENTORY MANAGEMENT
    // =========================================

    public static void addStock() {

        int id = readInt("Enter Product ID: ");

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        int quantity = readInt("Enter Quantity to Add: ");

        if (quantity <= 0 || quantity > Integer.MAX_VALUE - p.getQuantity()) {
            System.out.println("Invalid quantity!");
            return;
        }

        int previous = p.getQuantity();

        p.setQuantity(previous + quantity);

        System.out.println("Stock added successfully!");
        System.out.println("Previous Stock: " + previous);
        System.out.println("Added Stock: " + quantity);
        System.out.println("Available Stock: " + p.getQuantity());
    }

    public static void removeStock() {

        int id = readInt("Enter Product ID: ");

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        int quantity = readInt("Enter Quantity to Remove: ");

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (quantity > p.getQuantity()) {
            System.out.println("Insufficient stock!");
            return;
        }

        int previous = p.getQuantity();

        p.setQuantity(previous - quantity);

        System.out.println("Stock removed successfully!");
        System.out.println("Previous Stock: " + previous);
        System.out.println("Removed Stock: " + quantity);
        System.out.println("Available Stock: " + p.getQuantity());
    }

    public static void checkStock() {

        int id = readInt("Enter Product ID: ");

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
        } else {
            System.out.println("Product: " + p.getProductName());
            System.out.println("Available Stock: " + p.getQuantity());
        }
    }

    public static void viewInventory() {

        if (products.isEmpty()) {
            System.out.println("Inventory is empty!");
            return;
        }

        System.out.println("\n========== INVENTORY ==========");

        for (Product p : products) {

            System.out.println("\nProduct ID: " + p.getProductId());
            System.out.println("Product Name: " + p.getProductName());
            System.out.println("Quantity: " + p.getQuantity());

            if (p.getLocationId() != -1) {
                WarehouseLocation l = findLocation(p.getLocationId());

                if (l != null) {
                    System.out.println("Warehouse: " + l.getWarehouseName());
                    System.out.println("Section: " + l.getSection());
                    System.out.println("Rack: " + l.getRack());
                    System.out.println("Shelf: " + l.getShelf());
                }
            } else {
                System.out.println("Location: Not Assigned");
            }

            System.out.println("--------------------------------");
        }
    }

    public static void lowStockAlerts() {

        boolean found = false;

        System.out.println("\n========== LOW STOCK ALERTS ==========");

        for (Product p : products) {

            if (p.getQuantity() <= 5) {

                System.out.println("Product ID: " + p.getProductId());
                System.out.println("Product Name: " + p.getProductName());
                System.out.println("Remaining Stock: " + p.getQuantity());
                System.out.println("WARNING: Low Stock!");
                System.out.println("--------------------------------");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No low stock products found!");
        }
    }

    public static void inventoryMenu() {

        int choice;

        do {
            System.out.println("\n========== INVENTORY MANAGEMENT ==========");
            System.out.println("1. Add Stock");
            System.out.println("2. Remove Stock");
            System.out.println("3. Check Stock");
            System.out.println("4. View Inventory");
            System.out.println("5. Low Stock Alerts");
            System.out.println("6. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStock();
                    break;
                case 2:
                    removeStock();
                    break;
                case 3:
                    checkStock();
                    break;
                case 4:
                    viewInventory();
                    break;
                case 5:
                    lowStockAlerts();
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // =========================================
    // 3. WAREHOUSE LOCATION MANAGEMENT
    // =========================================

    public static void addLocation() {

        int id = readInt("Enter Location ID: ");

        if (findLocation(id) != null) {
            System.out.println("Location ID already exists!");
            return;
        }

        String warehouse = readString("Enter Warehouse Name: ");
        String city = readString("Enter City: ");
        String section = readString("Enter Section: ");
        String rack = readString("Enter Rack Number: ");
        String shelf = readString("Enter Shelf Number: ");

        WarehouseLocation l = new WarehouseLocation(
            id, warehouse, city, section, rack, shelf
        );

        locations.add(l);

        System.out.println("Warehouse location added successfully!");
    }

    public static void viewLocations() {

        if (locations.isEmpty()) {
            System.out.println("No warehouse locations available!");
            return;
        }

        System.out.println("\n========== WAREHOUSE LOCATIONS ==========");

        for (WarehouseLocation l : locations) {
            l.displayLocation();
        }
    }

    public static void searchLocation() {

        int id = readInt("Enter Location ID: ");

        WarehouseLocation l = findLocation(id);

        if (l == null) {
            System.out.println("Location not found!");
        } else {
            l.displayLocation();
        }
    }

    public static void updateLocation() {

        int id = readInt("Enter Location ID: ");

        WarehouseLocation l = findLocation(id);

        if (l == null) {
            System.out.println("Location not found!");
            return;
        }

        String warehouse = readString("Enter New Warehouse Name: ");
        String city = readString("Enter New City: ");
        String section = readString("Enter New Section: ");
        String rack = readString("Enter New Rack: ");
        String shelf = readString("Enter New Shelf: ");

        l.setWarehouseName(warehouse);
        l.setCity(city);
        l.setSection(section);
        l.setRack(rack);
        l.setShelf(shelf);

        System.out.println("Location updated successfully!");
    }

    public static void assignProductLocation() {

        int productId = readInt("Enter Product ID: ");

        Product p = findProduct(productId);

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        int locationId = readInt("Enter Location ID: ");

        WarehouseLocation l = findLocation(locationId);

        if (l == null) {
            System.out.println("Warehouse location not found!");
            return;
        }

        p.setLocationId(locationId);

        System.out.println("Product location assigned successfully!");
        System.out.println("Product: " + p.getProductName());
        System.out.println("Warehouse: " + l.getWarehouseName());
        System.out.println("Section: " + l.getSection());
    }

    public static void deleteLocation() {

        int id = readInt("Enter Location ID: ");

        WarehouseLocation l = findLocation(id);

        if (l == null) {
            System.out.println("Location not found!");
            return;
        }

        for (Product p : products) {
            if (p.getLocationId() == id) {
                System.out.println("Cannot delete! Products are assigned to this location.");
                return;
            }
        }

        locations.remove(l);

        System.out.println("Location deleted successfully!");
    }

    public static void locationMenu() {

        int choice;

        do {
            System.out.println("\n========== WAREHOUSE LOCATION MANAGEMENT ==========");
            System.out.println("1. Add Warehouse Location");
            System.out.println("2. View Locations");
            System.out.println("3. Search Location");
            System.out.println("4. Update Location");
            System.out.println("5. Assign Product Location");
            System.out.println("6. Delete Location");
            System.out.println("7. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addLocation();
                    break;
                case 2:
                    viewLocations();
                    break;
                case 3:
                    searchLocation();
                    break;
                case 4:
                    updateLocation();
                    break;
                case 5:
                    assignProductLocation();
                    break;
                case 6:
                    deleteLocation();
                    break;
                case 7:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }

    // =========================================
    // 4. SUPPLIER MANAGEMENT
    // =========================================

    public static void addSupplier() {

        int id = readInt("Enter Supplier ID: ");

        if (findSupplier(id) != null) {
            System.out.println("Supplier ID already exists!");
            return;
        }

        String name = readString("Enter Supplier Name: ");
        String contact = readString("Enter Contact Number: ");
        String email = readString("Enter Email: ");

        Supplier s = new Supplier(id, name, contact, email);

        suppliers.add(s);

        System.out.println("Supplier added successfully!");
    }

    public static void viewSuppliers() {

        if (suppliers.isEmpty()) {
            System.out.println("No suppliers available!");
            return;
        }

        System.out.println("\n========== SUPPLIER LIST ==========");

        for (Supplier s : suppliers) {
            s.displaySupplier();
        }
    }

    public static void searchSupplier() {

        int id = readInt("Enter Supplier ID: ");

        Supplier s = findSupplier(id);

        if (s == null) {
            System.out.println("Supplier not found!");
        } else {
            s.displaySupplier();
        }
    }

    public static void updateSupplier() {

        int id = readInt("Enter Supplier ID: ");

        Supplier s = findSupplier(id);

        if (s == null) {
            System.out.println("Supplier not found!");
            return;
        }

        String name = readString("Enter New Supplier Name: ");
        String contact = readString("Enter New Contact: ");
        String email = readString("Enter New Email: ");

        s.setSupplierName(name);
        s.setContact(contact);
        s.setEmail(email);

        System.out.println("Supplier updated successfully!");
    }

    public static void deleteSupplier() {

        int id = readInt("Enter Supplier ID: ");

        Supplier s = findSupplier(id);

        if (s == null) {
            System.out.println("Supplier not found!");
            return;
        }

        for (PurchaseOrder o : orders) {
            if (o.getSupplierId() == id) {
                System.out.println("Cannot delete supplier because purchase orders exist!");
                return;
            }
        }

        suppliers.remove(s);

        System.out.println("Supplier deleted successfully!");
    }

    public static void supplierMenu() {

        int choice;

        do {
            System.out.println("\n========== SUPPLIER MANAGEMENT ==========");
            System.out.println("1. Add Supplier");
            System.out.println("2. View Suppliers");
            System.out.println("3. Search Supplier");
            System.out.println("4. Update Supplier");
            System.out.println("5. Delete Supplier");
            System.out.println("6. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addSupplier();
                    break;
                case 2:
                    viewSuppliers();
                    break;
                case 3:
                    searchSupplier();
                    break;
                case 4:
                    updateSupplier();
                    break;
                case 5:
                    deleteSupplier();
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // =========================================
    // 5. PURCHASE MANAGEMENT
    // =========================================

    public static void createPurchaseOrder() {

        int orderId = readInt("Enter Purchase Order ID: ");

        if (findOrder(orderId) != null) {
            System.out.println("Purchase Order ID already exists!");
            return;
        }

        int productId = readInt("Enter Product ID: ");

        Product p = findProduct(productId);

        if (p == null) {
            System.out.println("Product not found! Add the product first.");
            return;
        }

        int supplierId = readInt("Enter Supplier ID: ");

        Supplier s = findSupplier(supplierId);

        if (s == null) {
            System.out.println("Supplier not found! Add the supplier first.");
            return;
        }

        int quantity = readInt("Enter Purchase Quantity: ");

        if (quantity <= 0) {
            System.out.println("Purchase quantity must be greater than zero!");
            return;
        }

        if (quantity > Integer.MAX_VALUE - p.getQuantity()) {
            System.out.println("This quantity is too large!");
            return;
        }

        double totalCost = quantity * p.getPrice();

        PurchaseOrder o = new PurchaseOrder(
            orderId, productId, supplierId, quantity, totalCost
        );

        orders.add(o);

        System.out.println("\nPurchase order created successfully!");
        System.out.println("Order ID: " + orderId);
        System.out.println("Product: " + p.getProductName());
        System.out.println("Supplier: " + s.getSupplierName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: Rs. " + totalCost);
        System.out.println("Status: Pending");
    }

    public static void viewPurchaseOrders() {

        if (orders.isEmpty()) {
            System.out.println("No purchase orders available!");
            return;
        }

        System.out.println("\n========== PURCHASE ORDERS ==========");

        for (PurchaseOrder o : orders) {
            o.displayOrder();
        }
    }

    public static void receivePurchaseOrder() {

        int id = readInt("Enter Purchase Order ID: ");

        PurchaseOrder o = findOrder(id);

        if (o == null) {
            System.out.println("Purchase order not found!");
            return;
        }

        if (o.getStatus().equals("Received")) {
            System.out.println("This purchase order has already been received!");
            return;
        }

        Product p = findProduct(o.getProductId());

        if (p == null) {
            System.out.println("Product not found!");
            return;
        }

        p.setQuantity(p.getQuantity() + o.getQuantity());

        o.setStatus("Received");

        System.out.println("\nPurchase received successfully!");
        System.out.println("Product: " + p.getProductName());
        System.out.println("Quantity Received: " + o.getQuantity());
        System.out.println("Updated Stock: " + p.getQuantity());
        System.out.println("Order Status: " + o.getStatus());
    }

    public static void purchaseMenu() {

        int choice;

        do {
            System.out.println("\n========== PURCHASE MANAGEMENT ==========");
            System.out.println("1. Create Purchase Order");
            System.out.println("2. View Purchase Orders");
            System.out.println("3. Receive Purchase Order");
            System.out.println("4. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    createPurchaseOrder();
                    break;
                case 2:
                    viewPurchaseOrders();
                    break;
                case 3:
                    receivePurchaseOrder();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    // =========================================
    // MAIN MENU
    // =========================================

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("       WAREHOUSE MANAGEMENT SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Product Management");
            System.out.println("2. Inventory Management");
            System.out.println("3. Warehouse Location Management");
            System.out.println("4. Supplier Management");
            System.out.println("5. Purchase Management");
            System.out.println("6. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    productMenu();
                    break;

                case 2:
                    inventoryMenu();
                    break;

                case 3:
                    locationMenu();
                    break;

                case 4:
                    supplierMenu();
                    break;

                case 5:
                    purchaseMenu();
                    break;

                case 6:
                    System.out.println("Thank you for using Warehouse Management System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}

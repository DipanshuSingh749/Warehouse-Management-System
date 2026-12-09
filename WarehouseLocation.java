
package ojtcode;

public class WarehouseLocation {

    private int locationId;
    private String warehouseName;
    private String city;
    private String section;
    private String rack;
    private String shelf;

    // Constructor
    public WarehouseLocation(int locationId, String warehouseName,
                             String city, String section,
                             String rack, String shelf) {

        this.locationId = locationId;
        this.warehouseName = warehouseName;
        this.city = city;
        this.section = section;
        this.rack = rack;
        this.shelf = shelf;
    }

    // Getters
    public int getLocationId() {
        return locationId;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public String getCity() {
        return city;
    }

    public String getSection() {
        return section;
    }

    public String getRack() {
        return rack;
    }

    public String getShelf() {
        return shelf;
    }

    // Setters
    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public void setRack(String rack) {
        this.rack = rack;
    }

    public void setShelf(String shelf) {
        this.shelf = shelf;
    }

    // Display location details
    public void displayLocation() {

        System.out.println("\nLocation ID: " + locationId);
        System.out.println("Warehouse: " + warehouseName);
        System.out.println("City: " + city);
        System.out.println("Section: " + section);
        System.out.println("Rack: " + rack);
        System.out.println("Shelf: " + shelf);

        System.out.println("--------------------------------");
    }
}

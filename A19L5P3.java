class Product {
    private int productId;
    private String name;
    private int categoryId;
    private double unitPrice;

    public Product(int productId, String name, int categoryId, double unitPrice) {
        this.productId = productId;
        this.name = name;
        this.categoryId = categoryId;
        this.unitPrice = unitPrice;
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    protected void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }
}

class ElectricalProduct extends Product {
    private String voltageRange;
    private double wattage;

    public ElectricalProduct(int productId, String name, int categoryId, double unitPrice, String voltageRange, double wattage) {
        super(productId, name, categoryId, unitPrice);
        this.voltageRange = voltageRange;
        this.wattage = wattage;
    }

    public void updateWattageAndPrice(double newWattage, double newPrice) {
        this.wattage = newWattage;
        setUnitPrice(newPrice);
    }

    public void displayDetails() {
        System.out.println("Product ID: " + getProductId());
        System.out.println("Name: " + getName());
        System.out.println("Category ID: " + getCategoryId());
        System.out.println("Unit Price: " + getUnitPrice());
        System.out.println("Voltage Range: " + voltageRange);
        System.out.println("Wattage: " + wattage);
    }
}

public class A19L5P3 {
    public static void main(String[] args) {
        ElectricalProduct ep = new ElectricalProduct(101, "Bulb", 1, 5.99, "110-220V", 60.0);
        System.out.println("Initial Details:");
        ep.displayDetails();

        ep.updateWattageAndPrice(100.0, 7.99);
        System.out.println("\nUpdated Details:");
        ep.displayDetails();
    }
}
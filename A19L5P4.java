class Fruit{
    private String name;
    private boolean isSingleFruit; // true for single, false for bunch
    private double price;

    public Fruit(String name, boolean isSingleFruit, double price) {
        this.name = name;
        this.isSingleFruit = isSingleFruit;
        this.price = price;
    }

    public void displayFruit() {
        System.out.println("Name: " + name);
        System.out.println("Type: " + (isSingleFruit ? "Single fruit" : "Bunch fruit"));
        System.out.println("Price: " + price);
    }
}

public class A19L5P4 {
    public static void main(String[] args) {
        Fruit apple = new Fruit("Apple", true, 1.50);
        Fruit banana = new Fruit("Banana", false, 0.75);

        System.out.println("Fruit 1:");
        apple.displayFruit();

        System.out.println("\nFruit 2:");
        banana.displayFruit();
    }
}
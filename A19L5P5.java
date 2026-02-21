public class A19L5P5{
    private static final double TAX_RATE = 0.15;
    private static final double HOURLY_RATE = 12.0;

    public static double calculateTax(double grossPay) {
        return grossPay * TAX_RATE;
    }

    public static double calculateNetPay(double hours) {
        double grossPay = hours * HOURLY_RATE;
        double tax = calculateTax(grossPay);
        return grossPay - tax;
    }

    public static void main(String[] args) {
        double hours = 40.0; // Example
        double netPay = calculateNetPay(hours);
        System.out.println("Net Pay for " + hours + " hours: " + netPay);
    }
}
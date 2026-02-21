// program for User-defined exception
class NotHexadecimalException extends Exception {
    public NotHexadecimalException(String message) {
        super(message);
    }
}

public class A19L5P2 {
    public static void main(String[] args) {
        String number = "1A3F"; // Change this to test different values, e.g., "G123" for invalid

        try {
            if (isHexadecimal(number)) {
                System.out.println("It is a hexadecimal number.");
            } else {
                throw new NotHexadecimalException("Not a hexadecimal number.");
            }
        } catch (NotHexadecimalException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Ending the program");
        }
    }

    private static boolean isHexadecimal(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char ch = Character.toUpperCase(str.charAt(i));
            if (!((ch >= '0' && ch <= '9') || (ch >= 'A' && ch <= 'F'))) {
                return false;
            }
        }
        return true;
    }
}
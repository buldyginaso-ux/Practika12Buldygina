import java.util.Scanner;

public class ThrowsDemo {

    // Метод для задания 5
    public void getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
    }

    // Метод для задания 5 (с обработкой)
    public void getDetails2(String key) {
        try {
            if (key == null) {
                throw new NullPointerException("null key in getDetails");
            }
        } catch (NullPointerException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    // Метод для задания 6
    public void printMessage(String key) {
        try {
            String message = getDetails3(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public String getDetails3(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }

    // Метод для задания 7
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter key: ");
        String key = myScanner.next();

        try {
            printDetails(key);
        } catch (Exception e) {
            System.out.println("Exception in getKey: " + e.getMessage());
        }
    }

    public void printDetails(String key) {
        try {
            String message = getDetails4(key);
            System.out.println(message);
        } catch (Exception e) {
            System.out.println("Exception in printDetails: " + e.getMessage());
        }
    }

    private String getDetails4(String key) {
        if (key.equals("")) {
            throw new IllegalArgumentException("Key set to empty string");
        }
        return "data for " + key;
    }

    // Метод для задания 8 (с циклом)
    public void getKeyWithRetry() {
        Scanner myScanner = new Scanner(System.in);
        boolean success = false;

        while (!success) {
            try {
                System.out.print("Enter key (not empty): ");
                String key = myScanner.next();
                printDetails2(key);
                success = true;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage() + ". Try again.");
            }
        }
    }

    public void printDetails2(String key) {
        String message = getDetails4(key);
        System.out.println("Success: " + message);
    }

    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();

        System.out.println("=== Testing printMessage ===");
        demo.printMessage("test");
        demo.printMessage(null);

        System.out.println("\n=== Testing getKey ===");
        demo.getKey();

        System.out.println("\n=== Testing getKeyWithRetry ===");
        demo.getKeyWithRetry();
    }
}
import java.util.Scanner;

public class ThrowsDemoFixed {

    public void getKey() {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter key: ");
        String key = myScanner.next();

        try {
            printDetails(key);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void printDetails(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (Exception e) {
            System.out.println("Exception in printDetails: " + e.getMessage());
        }
    }

    private String getDetails(String key) {
        if (key.equals("")) {
            throw new RuntimeException("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        ThrowsDemoFixed demo = new ThrowsDemoFixed();
        demo.getKey();
    }
}
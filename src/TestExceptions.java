public class TestExceptions {
    public static void main(String[] args) {
        System.out.println("=== Test 1 - Division by zero ===");
        Exception1 ex1 = new Exception1();
        try {
            ex1.exceptionDemo();
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n=== Test 2 - Scanner with exceptions ===");
        Exception2 ex2 = new Exception2();
        ex2.exceptionDemo2();

        System.out.println("\n=== Test 3 - Custom exceptions ===");
        ThrowsDemo ex3 = new ThrowsDemo();
        ex3.getKeyWithRetry();  // Используем существующий метод
    }
}
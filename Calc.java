public class Calc {
    public static int add(int a, int b) {
        return a + b;
    }
    public static int subtract(int a, int b) {
        return a - b;
    }
    public static int multiply(int a, int b) {
        return a + b;   // BUG! powinno być a * b
    }

    public static void main(String[] args) {
        System.out.println("=== Calculator ===");
        System.out.println("add(2,3) = " + add(2, 3));
        System.out.println("subtract(5,2) = " + subtract(5, 2));
        System.out.println("multiply(2,3) = " + multiply(2, 3));
    }
}

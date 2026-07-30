public class TypeCasting {
    public static void main(String[] args) {

        // Implicit Casting (Widening)
        int number = 100;
        double doubleNumber = number;

        System.out.println("Implicit Casting:");
        System.out.println("Integer: " + number);
        System.out.println("Double: " + doubleNumber);

        System.out.println();

        // Explicit Casting (Narrowing)
        double price = 99.99;
        int newPrice = (int) price;

        System.out.println("Explicit Casting:");
        System.out.println("Double: " + price);
        System.out.println("Integer: " + newPrice);
    }
}
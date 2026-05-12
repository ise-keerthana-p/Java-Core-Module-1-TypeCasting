
/*
 * Type Casting in Java:
 * Type casting means converting one data type into another data type.
 *
 * Two types:
 * 1. Widening Type Casting (Implicit)
 * 2. Narrowing Type Casting (Explicit)
 */

public class TypeCasting {

    public static void main(String[] args) {

        // WIDENING TYPE CASTING (Implicit)
        /*
         * Converting smaller data type into larger data type
         * byte → short → int → long → float → double
         */

        int marks = 85;   // integer value (real-time example: student marks)

        double totalMarks = marks;  // automatic conversion int → double

        System.out.println("Widening Casting Example:");
        System.out.println("Original int value: " + marks);
        System.out.println("Converted double value: " + totalMarks);

        // NARROWING TYPE CASTING (Explicit)
        /*
         * Converting larger data type into smaller data type
         * Requires manual conversion using ()
         */

        double price = 199.99;  // decimal value (real-time example: product price)

        int roundedPrice = (int) price;  // explicit conversion double → int

        System.out.println("\nNarrowing Casting Example:");
        System.out.println("Original double value: " + price);
        System.out.println("Converted int value: " + roundedPrice);

        // CHARACTER TYPE CASTING EXAMPLE
        int asciiValue = 65;

        char letter = (char) asciiValue;

        System.out.println("\nCharacter Type Casting Example:");
        System.out.println("ASCII Value: " + asciiValue);
        System.out.println("Converted Character: " + letter);

    }
}
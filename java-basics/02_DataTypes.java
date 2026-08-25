/*
 * Topic: Data Types in Java
 * Java is a statically-typed language — every variable must have a declared type.
 * Data types are divided into two categories: Primitive and Non-Primitive (Reference).
 */

public class DataTypes {
    public static void main(String[] args) {

        // ---------- PRIMITIVE DATA TYPES (8 total) ----------

        // 1. Integer types
        byte byteVar = 10;             // 1 byte,  range: -128 to 127
        short shortVar = 1000;         // 2 bytes, range: -32,768 to 32,767
        int intVar = 100000;           // 4 bytes, range: -2^31 to 2^31-1
        long longVar = 10000000000L;   // 8 bytes, needs 'L' suffix

        // 2. Floating-point types
        float floatVar = 5.75f;        // 4 bytes, needs 'f' suffix
        double doubleVar = 19.99;      // 8 bytes, default for decimals

        // 3. Character type
        char charVar = 'J';            // 2 bytes, single 16-bit Unicode character

        // 4. Boolean type
        boolean boolVar = true;        // 1 bit (conceptually), true or false only

        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + boolVar);

        // ---------- NON-PRIMITIVE (REFERENCE) DATA TYPES ----------
        // These store references to objects, not the actual value.
        // Examples: String, Arrays, Classes, Interfaces

        String strVar = "Hello Java";          // String is a class, not primitive
        int[] arrVar = {1, 2, 3, 4, 5};         // Array

        System.out.println("String: " + strVar);
        System.out.print("Array: ");
        for (int num : arrVar) {
            System.out.print(num + " ");
        }
        System.out.println();

        // ---------- TYPE CASTING ----------

        // Widening (Implicit) — smaller to larger type, done automatically
        int myInt = 9;
        double myDouble = myInt; // int -> double
        System.out.println("Widening: int to double = " + myDouble);

        // Narrowing (Explicit) — larger to smaller type, needs manual casting
        double anotherDouble = 9.78;
        int anotherInt = (int) anotherDouble; // double -> int
        System.out.println("Narrowing: double to int = " + anotherInt);

        // ---------- DEFAULT VALUES (for reference) ----------
        // byte, short, int, long -> 0
        // float, double          -> 0.0
        // char                   -> '\u0000'
        // boolean                -> false
        // String/objects         -> null
    }
}

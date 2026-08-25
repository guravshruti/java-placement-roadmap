/*
 * Topic: Variables in Java
 * A variable is a container that holds data which can be changed during program execution.
 */

public class Variables {
    public static void main(String[] args) {

        // 1. Declaring and initializing variables
        int age = 20;
        double price = 99.99;
        char grade = 'A';
        boolean isStudent = true;
        String name = "Shruti";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Price: " + price);
        System.out.println("Grade: " + grade);
        System.out.println("Is Student: " + isStudent);

        // 2. Declaring first, assigning later
        int marks;
        marks = 95;
        System.out.println("Marks: " + marks);

        // 3. Multiple variables of the same type in one line
        int x = 10, y = 20, z = 30;
        System.out.println("x: " + x + ", y: " + y + ", z: " + z);

        // 4. Constants using 'final' (value cannot change once assigned)
        final double PI = 3.14159;
        System.out.println("Value of PI: " + PI);

        // 5. Type of variables based on scope
        // - Local variable   : declared inside a method (like all above)
        // - Instance variable: declared inside a class, outside methods
        // - Static variable  : declared with 'static' keyword, shared across all objects

        // 6. Variable naming rules/conventions
        // - Must start with a letter, $ or _
        // - camelCase is standard (e.g., studentName, totalMarks)
        // - Cannot use Java reserved keywords (int, class, public, etc.)

        int studentAge = 21; // good practice
        System.out.println("Student Age: " + studentAge);
    }
}

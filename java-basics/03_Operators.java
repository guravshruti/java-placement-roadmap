/*
 * Topic: Operators in Java
 * Operators are special symbols used to perform operations on variables and values.
 */

public class Operators {
    public static void main(String[] args) {

        int a = 15, b = 4;

        // ---------- 1. ARITHMETIC OPERATORS ----------
        System.out.println("---- Arithmetic Operators ----");
        System.out.println("a + b = " + (a + b));   // Addition
        System.out.println("a - b = " + (a - b));   // Subtraction
        System.out.println("a * b = " + (a * b));   // Multiplication
        System.out.println("a / b = " + (a / b));   // Division (integer division here)
        System.out.println("a % b = " + (a % b));   // Modulus (remainder)

        // ---------- 2. UNARY OPERATORS ----------
        System.out.println("\n---- Unary Operators ----");
        int x = 5;
        System.out.println("x++ (post-increment) = " + (x++)); // uses 5, then becomes 6
        System.out.println("Now x = " + x);
        System.out.println("++x (pre-increment) = " + (++x));  // becomes 7, then uses 7
        System.out.println("-x = " + (-x));                    // unary minus

        // ---------- 3. ASSIGNMENT OPERATORS ----------
        System.out.println("\n---- Assignment Operators ----");
        int c = 10;
        c += 5;  System.out.println("c += 5  -> " + c);
        c -= 3;  System.out.println("c -= 3  -> " + c);
        c *= 2;  System.out.println("c *= 2  -> " + c);
        c /= 4;  System.out.println("c /= 4  -> " + c);
        c %= 3;  System.out.println("c %= 3  -> " + c);

        // ---------- 4. RELATIONAL (COMPARISON) OPERATORS ----------
        System.out.println("\n---- Relational Operators ----");
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        // ---------- 5. LOGICAL OPERATORS ----------
        System.out.println("\n---- Logical Operators ----");
        boolean p = true, q = false;
        System.out.println("p && q (AND) : " + (p && q));
        System.out.println("p || q (OR)  : " + (p || q));
        System.out.println("!p (NOT)     : " + (!p));

        // ---------- 6. BITWISE OPERATORS ----------
        System.out.println("\n---- Bitwise Operators ----");
        int m = 5, n = 3; // 5 = 0101, 3 = 0011
        System.out.println("m & n  = " + (m & n));   // AND
        System.out.println("m | n  = " + (m | n));   // OR
        System.out.println("m ^ n  = " + (m ^ n));   // XOR
        System.out.println("~m     = " + (~m));      // NOT
        System.out.println("m << 1 = " + (m << 1));  // Left shift
        System.out.println("m >> 1 = " + (m >> 1));  // Right shift

        // ---------- 7. TERNARY OPERATOR ----------
        System.out.println("\n---- Ternary Operator ----");
        int num = 10;
        String result = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println(num + " is " + result);

        // ---------- 8. instanceof OPERATOR ----------
        System.out.println("\n---- instanceof Operator ----");
        String str = "Hello";
        System.out.println("str instanceof String: " + (str instanceof String));
    }
}

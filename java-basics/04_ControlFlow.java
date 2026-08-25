/*
 * Topic: Control Flow in Java
 * Control flow statements decide the order in which code executes based on conditions.
 * Covers: if-else, switch statement
 */

public class ControlFlow {
    public static void main(String[] args) {

        // ---------- 1. IF STATEMENT ----------
        System.out.println("---- if Statement ----");
        int age = 20;
        if (age >= 18) {
            System.out.println("Eligible to vote");
        }

        // ---------- 2. IF-ELSE STATEMENT ----------
        System.out.println("\n---- if-else Statement ----");
        int num = 7;
        if (num % 2 == 0) {
            System.out.println(num + " is Even");
        } else {
            System.out.println(num + " is Odd");
        }

        // ---------- 3. IF-ELSE-IF LADDER ----------
        System.out.println("\n---- if-else-if Ladder ----");
        int marks = 85;
        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 75) {
            System.out.println("Grade: A");
        } else if (marks >= 60) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        // ---------- 4. NESTED IF ----------
        System.out.println("\n---- Nested if ----");
        int a = 10, b = 20, c = 5;
        if (a > b) {
            if (a > c) {
                System.out.println("a is largest");
            }
        } else {
            if (b > c) {
                System.out.println("b is largest");
            }
        }

        // ---------- 5. SWITCH STATEMENT (traditional) ----------
        System.out.println("\n---- switch Statement ----");
        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                 System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Invalid day");
        }
        // Note: 'break' is important — without it, execution falls through
        // to the next case (this is called "fall-through" behavior)

        // ---------- 6. SWITCH EXPRESSION (Java 14+, modern syntax) ----------
        System.out.println("\n---- switch Expression (modern) ----");
        int monthNum = 8;
        String season = switch (monthNum) {
            case 12, 1, 2 -> "Winter";
            case 3, 4, 5 -> "Spring";
            case 6, 7, 8 -> "Summer";
            case 9, 10, 11 -> "Autumn";
            default -> "Invalid month";
        };
        System.out.println("Season: " + season);
    }
}

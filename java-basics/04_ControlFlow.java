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

# Loops in Java – Practice Programs

## 1. Print Numbers from 1 to N

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
    }
}
```

## 2. Print Numbers from N to 1

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = n; i >= 1; i--) {
            System.out.print(i + " ");
        }
    }
}
```

## 3. Print Even Numbers from 1 to N

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 2; i <= n; i += 2) {
            System.out.print(i + " ");
        }
    }
}
```

## 4. Print Odd Numbers from 1 to N

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= n; i += 2) {
            System.out.print(i + " ");
        }
    }
}
```

## 5. Find the Sum of First N Natural Numbers

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sum = 0;

        for(int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println(sum);
    }
}
```

## 6. Find the Sum of Even Numbers from 1 to N

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sum = 0;

        for(int i = 2; i <= n; i += 2) {
            sum += i;
        }

        System.out.println(sum);
    }
}
```

## 7. Find the Factorial of a Number

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        long fact = 1;

        for(int i = 1; i <= n; i++) {
            fact *= i;
        }

        System.out.println(fact);
    }
}
```

## 8. Print the Multiplication Table

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }
}
```

## 9. Count the Number of Digits

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int count = 0;

        if(n == 0) {
            count = 1;
        } else {
            n = Math.abs(n);

            while(n > 0) {
                count++;
                n /= 10;
            }
        }

        System.out.println(count);
    }
}
```

## 10. Find the Sum of Digits

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        n = Math.abs(n);
        int sum = 0;

        while(n > 0) {
            sum += n % 10;
            n /= 10;
        }

        System.out.println(sum);
    }
}
```

## 11. Reverse a Number

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int reverse = 0;

        while(n != 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n /= 10;
        }

        System.out.println(reverse);
    }
}
```

## 12. Check Whether a Number is Palindrome

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int original = n;
        int reverse = 0;

        while(n > 0) {
            int digit = n % 10;
            reverse = reverse * 10 + digit;
            n /= 10;
        }

        if(original >= 0 && original == reverse)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}
```

## 13. Check Whether a Number is Prime

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        boolean isPrime = n > 1;

        for(int i = 2; i <= n / i; i++) {
            if(n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if(isPrime)
            System.out.println("Prime");
        else
            System.out.println("Not Prime");
    }
}
```

## 14. Print All Prime Numbers from 1 to N

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int num = 2; num <= n; num++) {
            boolean isPrime = true;

            for(int i = 2; i <= num / i; i++) {
                if(num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if(isPrime)
                System.out.print(num + " ");
        }
    }
}
```

## 15. Check Whether a Number is Armstrong

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int original = n;
        int temp = n;
        int digits = 0;
        int sum = 0;

        while(temp > 0) {
            digits++;
            temp /= 10;
        }

        temp = n;

        while(temp > 0) {
            int digit = temp % 10;
            sum += (int)Math.pow(digit, digits);
            temp /= 10;
        }

        if(original >= 0 && sum == original)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");
    }
}
```

## 16. Print Fibonacci Series

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int a = 0, b = 1;

        for(int i = 1; i <= n; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
    }
}
```

## 17. Find GCD of Two Numbers

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = Math.abs(sc.nextInt());
        int b = Math.abs(sc.nextInt());

        while(b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println(a);
    }
}
```

## 18. Find LCM of Two Numbers

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = Math.abs(sc.nextInt());
        int b = Math.abs(sc.nextInt());

        int x = a, y = b;

        while(y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }

        int gcd = x;

        if(a == 0 || b == 0)
            System.out.println(0);
        else
            System.out.println((long)a / gcd * b);
    }
}
```

## 19. Check Whether a Number is Perfect

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sum = 0;

        for(int i = 1; i <= n / 2; i++) {
            if(n % i == 0) {
                sum += i;
            }
        }

        if(n > 1 && sum == n)
            System.out.println("Perfect Number");
        else
            System.out.println("Not Perfect Number");
    }
}
```

## 20. Print All Factors of a Number

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            if(n % i == 0) {
                System.out.print(i + " ");
            }
        }
    }
}
```

## 21. Print a Right-Angled Triangle Pattern

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

## 22. Print an Inverted Right-Angled Triangle

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = n; i >= 1; i--) {
            for(int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

## 23. Print a Number Triangle

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
```

## 24. Print a Pyramid Pattern

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            for(int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
```

## 25. Print Floyd's Triangle

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int num = 1;

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }
}
```

## 26. Print a Hollow Square Pattern

```java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= n; j++) {
                if(i == 1 || i == n || j == 1 || j == n)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
}
```

## 27. Demonstrate Break Statement

```java
public class Main {
    public static void main(String[] args) {

        for(int i = 1; i <= 10; i++) {
            if(i == 5)
                break;

            System.out.print(i + " ");
        }
    }
}
```

## 28. Demonstrate Continue Statement

```java
public class Main {
    public static void main(String[] args) {

        for(int i = 1; i <= 10; i++) {
            if(i == 5)
                continue;

            System.out.print(i + " ");
        }
    }
}
```

## 29. Demonstrate Nested Loops

```java
public class Main {
    public static void main(String[] args) {

        for(int i = 1; i <= 3; i++) {
            for(int j = 1; j <= 3; j++) {
                System.out.println(i + " " + j);
            }
        }
    }
}
```

## 30. Demonstrate Do-While Loop

```java
public class Main {
    public static void main(String[] args) {

        int i = 1;

        do {
            System.out.print(i + " ");
            i++;
        } while(i <= 5);
    }
}
```

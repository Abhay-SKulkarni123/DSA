package Basics;
import java.util.Scanner;

public class Functions1 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        // maximumAndMinimum();
        // checkEvenOrOdd();
        // votingEligibility();
        // addition();
        // multiplication();
        // circleCalculations();
        // checkPrime();
        // grades();
        // calculateFactorial();
        // checkPalindrome();
        // checkPythagoreanTriplet();
        // printPrimesInRange();
        // calculateNaturalNumberSum();
    }

    // 1. Maximum and Minimum Among Three Numbers
    static void maximum(int a, int b, int c) {
        int max = Math.max(a, Math.max(b, c));
        System.out.println("Maximum = " + max);
    }
    static void minimum(int a, int b, int c) {
        int min = Math.min(a, Math.min(b, c));
        System.out.println("Minimum = " + min);
    }
    static void maximumAndMinimum() {
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        maximum(a, b, c);
        minimum(a, b, c);
    }

    // 2. Even or Odd
    static void evenOrOdd(int n) {
        if (n % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
    static void checkEvenOrOdd() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        evenOrOdd(n);
    }


    // 3. Voting Eligibility
    static boolean isEligibleToVote(int age) {
        return age >= 18;
    }
    static void votingEligibility() {
        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (isEligibleToVote(age)) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
        }
    }

    // 4. Addition Using Method
    static int add(int a, int b) {
        return a + b;
    }
    static void addition() {
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Sum = " + add(a, b));
    }

    // 5. Product of Two Numbers
    static int multiply(int a, int b) {
        return a * b;
    }
    static void multiplication() {
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Product = " + multiply(a, b));
    }

    // 6. Circumference and Area of Circle
    static double circleArea(double radius) {
        return Math.PI * radius * radius;
    }
    static double circumference(double radius) {
        return 2 * Math.PI * radius;
    }
    static void circleCalculations() {
        System.out.print("Enter radius: ");
        double radius = sc.nextDouble();
        if (radius < 0) {
            System.out.println("Radius cannot be negative.");
            return;
        }
        System.out.println("Area = " + circleArea(radius));
        System.out.println("Circumference = " + circumference(radius));
    }

    // 7. Prime Number
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    static void checkPrime() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (isPrime(n)) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not a Prime Number");
        }
    }

    // 8. Calculate Grades
    static String calculateGrade(int marks) {
        if (marks < 0 || marks > 100) {
            return "Invalid Marks";
        }
        if (marks >= 91) {
            return "AA";
        } else if (marks >= 81) {
            return "AB";
        } else if (marks >= 71) {
            return "BB";
        } else if (marks >= 61) {
            return "BC";
        } else if (marks >= 51) {
            return "CD";
        } else if (marks >= 41) {
            return "DD";
        } else {
            return "Fail";
        }
    }
    static void grades() {
        System.out.print("Enter marks out of 100: ");
        int marks = sc.nextInt();
        System.out.println("Grade = " + calculateGrade(marks));
    }

    // 9. Factorial Using Method
    static long Factorial(int n) {
        if (n < 0 || n > 20) {
            return -1;
        }
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
    static void calculateFactorial() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long result = Factorial(n);
        if (result == -1) {
            System.out.println("Enter a number between 0 and 20.");
        } else {
            System.out.println("Factorial = " + result);
        }
    }

    // 10. Palindrome Number Using Parameter
    static boolean isPalindrome(int n) {
        if (n < 0) {
            return false;
        }
        int original = n;
        int reversed = 0;
        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }
        return original == reversed;
    }
    static void checkPalindrome() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (isPalindrome(n)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }

    // 11. Pythagorean Triplet
    static boolean isPythagoreanTriplet(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return false;
        }
        long x = a;
        long y = b;
        long z = c;
        return x * x + y * y == z * z ||  x * x + z * z == y * y ||  y * y + z * z == x * x;
    }
    static void checkPythagoreanTriplet() {
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if (isPythagoreanTriplet(a, b, c)) {
            System.out.println("Pythagorean Triplet");
        } else {
            System.out.println("Not a Pythagorean Triplet");
        }
    }

    // 12. Prime Numbers Between Two Given Numbers
    static void primeNumbersInRange(int start, int end) {
        if (start > end) {
            System.out.println("Invalid range.");
            return;
        }
        for (int i = Math.max(2, start); i <= end; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
    static void printPrimesInRange() {
        System.out.print("Enter starting number: ");
        int start = sc.nextInt();
        System.out.print("Enter ending number: ");
        int end = sc.nextInt();
        primeNumbersInRange(start, end);
    }

    // 13. Sum of First N Natural Numbers
    static long sumOfNaturalNumbers(int n) {
        if (n < 0) {
            throw new IllegalArgumentException(
                    "N must be non-negative."
            );
        }
        return (long) n * (n + 1) / 2;
    }
    static void calculateNaturalNumberSum() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        try {
            System.out.println(
                    "Sum = " + sumOfNaturalNumbers(n)
            );
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

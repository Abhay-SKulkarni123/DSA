package Basics;
import java.util.*;

public class Conditionals2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        // factorial();
        // electricityBill();
        // averageOfNNumbers();
        // discountOfProduct();
        // distanceBetweenTwoPoints();
        // commissionPercentage();
        // power();
        // depreciation();
        // battingAverage();
        // calculateCGPA();
        // compoundInterest();
        // averageMarks();
        // sumOfNNumbers();
        // armstrongNumber();
        // ncrAndNpr();
        // reverseString();
        // palindromeNumber();
        // futureInvestmentValue();
        // hcfOfTwoNumbers();
        // lcmOfTwoNumbers();
        // vowelOrConsonant();
        // perfectNumber();
        // leapYear();
        // sumOfDigits();
        // evenDaysInAugust();
        // sumOfNumberCategories();

    }
    // 1. Factorial Program
    static void factorial() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
            return;
        }

        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        System.out.println("Factorial = " + fact);
    }

    // 2. Calculate Electricity Bill
    static void electricityBill() {
        System.out.print("Enter units consumed: ");
        double units = sc.nextDouble();

        double bill;

        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 200) {
            bill = 100 * 1.5 + (units - 100) * 2.5;
        } else if (units <= 300) {
            bill = 100 * 1.5 + 100 * 2.5 + (units - 200) * 4;
        } else {
            bill = 100 * 1.5 + 100 * 2.5 + 100 * 4
                    + (units - 300) * 5;
        }

        System.out.println("Electricity Bill = " + bill);
    }

    // 3. Calculate Average of N Numbers
    static void averageOfNNumbers() {
        System.out.print("Enter how many numbers: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter a positive count.");
            return;
        }

        double sum = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter number " + i + ": ");
            sum += sc.nextDouble();
        }

        System.out.println("Average = " + (sum / n));
    }

    // 4. Calculate Discount of Product
    static void discountOfProduct() {
        System.out.print("Enter original price: ");
        double price = sc.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discount = sc.nextDouble();

        double discountAmount = price * discount / 100;
        double finalPrice = price - discountAmount;

        System.out.println("Discount Amount = " + discountAmount);
        System.out.println("Final Price = " + finalPrice);
    }

    // 5. Calculate Distance Between Two Points
    static void distanceBetweenTwoPoints() {
        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        double distance = Math.sqrt(
                Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2)
        );

        System.out.println("Distance = " + distance);
    }

    // 6. Calculate Commission Percentage
    static void commissionPercentage() {
        System.out.print("Enter total sales: ");
        double sales = sc.nextDouble();

        System.out.print("Enter commission earned: ");
        double commission = sc.nextDouble();

        if (sales <= 0) {
            System.out.println("Sales must be greater than zero.");
            return;
        }

        double percentage = (commission / sales) * 100;

        System.out.println("Commission Percentage = " + percentage + "%");
    }

    // 7. Power in Java
    static void power() {
        System.out.print("Enter base: ");
        double base = sc.nextDouble();

        System.out.print("Enter exponent: ");
        int exponent = sc.nextInt();

        if (base == 0 && exponent < 0) {
            System.out.println("Undefined result.");
            return;
        }

        double result = Math.pow(base, exponent);

        System.out.println("Result = " + result);
    }

    // 8. Calculate Depreciation of Value
    static void depreciation() {
        System.out.print("Enter original value: ");
        double originalValue = sc.nextDouble();

        System.out.print("Enter depreciation rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter number of years: ");
        int years = sc.nextInt();

        double value = originalValue *
                Math.pow(1 - rate / 100, years);

        System.out.println("Depreciated Value = " + value);
    }

    // 9. Calculate Batting Average
    static void battingAverage() {
        System.out.print("Enter total runs: ");
        double runs = sc.nextDouble();

        System.out.print("Enter number of times dismissed: ");
        int dismissals = sc.nextInt();

        if (dismissals == 0) {
            System.out.println("Batting average is undefined.");
            return;
        }

        System.out.println("Batting Average = " + (runs / dismissals));
    }

    // 10. Calculate CGPA
    static void calculateCGPA() {
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of subjects.");
            return;
        }

        double sum = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter grade point for subject " + i + ": ");
            sum += sc.nextDouble();
        }

        double cgpa = sum / n;

        System.out.println("CGPA = " + cgpa);
    }

    // 11. Compound Interest
    static void compoundInterest() {
        System.out.print("Enter principal: ");
        double principal = sc.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter time in years: ");
        double time = sc.nextDouble();

        double amount = principal *
                Math.pow(1 + rate / 100, time);

        double interest = amount - principal;

        System.out.println("Total Amount = " + amount);
        System.out.println("Compound Interest = " + interest);
    }

    // 12. Calculate Average Marks
    static void averageMarks() {
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of subjects.");
            return;
        }

        double total = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter marks for subject " + i + ": ");
            total += sc.nextDouble();
        }

        System.out.println("Average Marks = " + (total / n));
    }

    // 13. Sum of N Numbers
    static void sumOfNNumbers() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        long sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum = " + sum);
    }

    // 14. Armstrong Number
    static void armstrongNumber() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Not an Armstrong number.");
            return;
        }

        int original = n;
        int digits = String.valueOf(n).length();
        long sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += (long) Math.pow(digit, digits);
            n /= 10;
        }

        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }

    // 15. Find NCr and NPr
    static void ncrAndNpr() {
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.print("Enter r: ");
        int r = sc.nextInt();

        if (n < 0 || r < 0 || r > n) {
            System.out.println("Invalid values.");
            return;
        }

        long nFact = factorialValue(n);
        long rFact = factorialValue(r);
        long nrFact = factorialValue(n - r);

        long ncr = nFact / (rFact * nrFact);
        long npr = nFact / nrFact;

        System.out.println("NCr = " + ncr);
        System.out.println("NPr = " + npr);
    }

    static long factorialValue(int n) {
        long fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    // 16. Reverse a String
    static void reverseString() {
        System.out.print("Enter a string: ");
        String str = sc.next();

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }

        System.out.println("Reversed String = " + reversed);
    }

    // 17. Check Palindrome Number
    static void palindromeNumber() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Not a Palindrome.");
            return;
        }

        int original = n;
        int reversed = 0;

        while (n > 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }

        if (original == reversed) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }
    }

    // 18. Future Investment Value
    static void futureInvestmentValue() {
        System.out.print("Enter present investment: ");
        double principal = sc.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter number of years: ");
        int years = sc.nextInt();

        double futureValue = principal *
                Math.pow(1 + rate / 100, years);

        System.out.println("Future Investment Value = " + futureValue);
    }

    // 19. HCF of Two Numbers
    static void hcfOfTwoNumbers() {
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        System.out.println("HCF = " + a);
    }

    // 20. LCM of Two Numbers
    static void lcmOfTwoNumbers() {
        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        if (a == 0 || b == 0) {
            System.out.println("LCM = 0");
            return;
        }

        int x = Math.abs(a);
        int y = Math.abs(b);

        int p = x;
        int q = y;

        while (q != 0) {
            int temp = q;
            q = p % q;
            p = temp;
        }

        long lcm = (long) x / p * y;

        System.out.println("LCM = " + lcm);
    }

    // 21. Vowel or Consonant
    static void vowelOrConsonant() {
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        ch = Character.toLowerCase(ch);

        if (ch < 'a' || ch > 'z') {
            System.out.println("Not an alphabet.");
        } else if (ch == 'a' || ch == 'e' ||
                ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println("Vowel");
        } else {
            System.out.println("Consonant");
        }
    }

    // 22. Perfect Number
    static void perfectNumber() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Not a Perfect Number");
            return;
        }

        int sum = 0;

        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }

        if (sum == n) {
            System.out.println("Perfect Number");
        } else {
            System.out.println("Not a Perfect Number");
        }
    }

    // 23. Check Leap Year
    static void leapYear() {
        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }
    }

    // 24. Sum of Digits
    static void sumOfDigits() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        n = Math.abs(n);
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            n /= 10;
        }

        System.out.println("Sum of Digits = " + sum);
    }

    // 25. Count Even Days in August
    static void evenDaysInAugust() {
        int count = 0;

        for (int day = 1; day <= 31; day++) {
            if (day % 2 == 0) {
                count++;
            }
        }

        System.out.println("Days ASK can go out = " + count);
    }

    // 26. Sum of Negative, Positive Even and Positive Odd Numbers
    static void sumOfNumberCategories() {
        int negativeSum = 0;
        int positiveEvenSum = 0;
        int positiveOddSum = 0;

        System.out.println("Enter numbers (0 to stop):");

        while (true) {
            int n = sc.nextInt();

            if (n == 0) {
                break;
            }

            if (n < 0) {
                negativeSum += n;
            } else if (n % 2 == 0) {
                positiveEvenSum += n;
            } else {
                positiveOddSum += n;
            }
        }

        System.out.println("Sum of Negative Numbers = " + negativeSum);
        System.out.println("Sum of Positive Even Numbers = " + positiveEvenSum);
        System.out.println("Sum of Positive Odd Numbers = " + positiveOddSum);
    }
}

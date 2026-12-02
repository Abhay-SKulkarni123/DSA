package Basics;
import java.util.Scanner;

public class Conditionals1 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        // areaOfCircle();
        // areaOfTriangle();
        // areaOfRectangle();
        // areaOfIsoscelesTriangle();
        // areaOfParallelogram();
        // areaOfRhombus();
        // areaOfEquilateralTriangle();
        // perimeterOfCircle();
        // perimeterOfEquilateralTriangle();
        // perimeterOfParallelogram();
        // perimeterOfRectangle();
        // perimeterOfSquare();
        // perimeterOfRhombus();
        // volumeOfCone();
        // volumeOfPrism();
        // volumeOfCylinder();
        // volumeOfSphere();
        // volumeOfPyramid();
        // curvedSurfaceAreaOfCylinder();
        // totalSurfaceAreaOfCube();
        // fibonacciSeries();
        // subtractProductAndSum();
        // printFactors();
        // sumUntilZero();
        // largestUntilZero();
        // additionOfTwoNumbers();
    }

    // 1. Area of Circle
    static void areaOfCircle() {
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        double area = Math.PI * r * r;
        System.out.println("Area of Circle = " + area);
    }

    // 2. Area of Triangle
    static void areaOfTriangle() {
        System.out.print("Enter base: ");
        double base = sc.nextDouble();

        System.out.print("Enter height: ");
        double height = sc.nextDouble();

        double area = 0.5 * base * height;
        System.out.println("Area of Triangle = " + area);
    }

    // 3. Area of Rectangle
    static void areaOfRectangle() {
        System.out.print("Enter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter breadth: ");
        double b = sc.nextDouble();

        System.out.println("Area = " + (l * b));
    }

    // 4. Area of Isosceles Triangle
    static void areaOfIsoscelesTriangle() {
        System.out.print("Enter equal side: ");
        double a = sc.nextDouble();

        System.out.print("Enter base: ");
        double b = sc.nextDouble();

        double height = Math.sqrt(a * a - (b * b / 4));
        double area = 0.5 * b * height;

        System.out.println("Area = " + area);
    }

    // 5. Area of Parallelogram
    static void areaOfParallelogram() {
        System.out.print("Enter base: ");
        double base = sc.nextDouble();

        System.out.print("Enter height: ");
        double height = sc.nextDouble();

        System.out.println("Area = " + (base * height));
    }

    // 6. Area of Rhombus
    static void areaOfRhombus() {
        System.out.print("Enter first diagonal: ");
        double d1 = sc.nextDouble();

        System.out.print("Enter second diagonal: ");
        double d2 = sc.nextDouble();

        System.out.println("Area = " + (0.5 * d1 * d2));
    }

    // 7. Area of Equilateral Triangle
    static void areaOfEquilateralTriangle() {
        System.out.print("Enter side: ");
        double a = sc.nextDouble();

        double area = (Math.sqrt(3) / 4) * a * a;
        System.out.println("Area = " + area);
    }

    // 8. Perimeter of Circle (Circumference)
    static void perimeterOfCircle() {
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        System.out.println("Perimeter = " + (2 * Math.PI * r));
    }

    // 9. Perimeter of Equilateral Triangle
    static void perimeterOfEquilateralTriangle() {
        System.out.print("Enter side: ");
        double a = sc.nextDouble();

        System.out.println("Perimeter = " + (3 * a));
    }

    // 10. Perimeter of Parallelogram
    static void perimeterOfParallelogram() {
        System.out.print("Enter first side: ");
        double a = sc.nextDouble();

        System.out.print("Enter second side: ");
        double b = sc.nextDouble();

        System.out.println("Perimeter = " + (2 * (a + b)));
    }

    // 11. Perimeter of Rectangle
    static void perimeterOfRectangle() {
        System.out.print("Enter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter breadth: ");
        double b = sc.nextDouble();

        System.out.println("Perimeter = " + (2 * (l + b)));
    }

    // 12. Perimeter of Square
    static void perimeterOfSquare() {
        System.out.print("Enter side: ");
        double a = sc.nextDouble();

        System.out.println("Perimeter = " + (4 * a));
    }

    // 13. Perimeter of Rhombus
    static void perimeterOfRhombus() {
        System.out.print("Enter side: ");
        double a = sc.nextDouble();

        System.out.println("Perimeter = " + (4 * a));
    }

    // 14. Volume of Cone
    static void volumeOfCone() {
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        double volume = (Math.PI * r * r * h) / 3;
        System.out.println("Volume = " + volume);
    }

    // 15. Volume of Prism
    static void volumeOfPrism() {
        System.out.print("Enter base area: ");
        double baseArea = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        System.out.println("Volume = " + (baseArea * h));
    }

    // 16. Volume of Cylinder
    static void volumeOfCylinder() {
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        System.out.println("Volume = " + (Math.PI * r * r * h));
    }

    // 17. Volume of Sphere
    static void volumeOfSphere() {
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        double volume = (4.0 / 3) * Math.PI * r * r * r;
        System.out.println("Volume = " + volume);
    }

    // 18. Volume of Pyramid
    static void volumeOfPyramid() {
        System.out.print("Enter base area: ");
        double baseArea = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        double volume = (baseArea * h) / 3;
        System.out.println("Volume = " + volume);
    }

    // 19. Curved Surface Area of Cylinder
    static void curvedSurfaceAreaOfCylinder() {
        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        System.out.println("CSA = " + (2 * Math.PI * r * h));
    }

    // 20. Total Surface Area of Cube
    static void totalSurfaceAreaOfCube() {
        System.out.print("Enter side: ");
        double a = sc.nextDouble();

        System.out.println("TSA = " + (6 * a * a));
    }

    // 21. Fibonacci Series
    static void fibonacciSeries() {
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        int first = 0;
        int second = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }

        System.out.println();
    }

    // 22. Subtract Product and Sum of Digits
    static void subtractProductAndSum() {
        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();

        int product = 1;
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;

            product *= digit;
            sum += digit;

            n = n / 10;
        }

        System.out.println("Result = " + (product - sum));
    }

    // 23. Print All Factors
    static void printFactors() {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Enter a positive number.");
            return;
        }

        System.out.println("Factors:");

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
            }
        }

        System.out.println();
    }

    // 24. Sum of Inputs Until Zero
    static void sumUntilZero() {
        int sum = 0;

        System.out.println("Enter numbers (0 to stop):");

        while (true) {
            int n = sc.nextInt();

            if (n == 0) {
                break;
            }

            sum += n;
        }

        System.out.println("Sum = " + sum);
    }

    // 25. Largest Number Until Zero
    static void largestUntilZero() {
        int largest = Integer.MIN_VALUE;
        boolean hasInput = false;

        System.out.println("Enter numbers (0 to stop):");

        while (true) {
            int n = sc.nextInt();

            if (n == 0) {
                break;
            }

            if (n > largest) {
                largest = n;
            }

            hasInput = true;
        }

        if (hasInput) {
            System.out.println("Largest = " + largest);
        } else {
            System.out.println("No numbers were entered.");
        }
    }

    // 26. Addition of Two Numbers
    static void additionOfTwoNumbers() {
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        System.out.println("Sum = " + (a + b));
    }
}

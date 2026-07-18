import java.util.Scanner;

class IllegalTriangleException extends Exception {
    public IllegalTriangleException(String messege) {
        super(messege);
    }
}

public class TriangleTryCatch {
    public static void checkTriangle(double side1, double side2, double side3) throws IllegalTriangleException {
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new IllegalTriangleException("Triangle sides must be positive");
        }

        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            throw new IllegalTriangleException("Invalid triangle sides");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter side 1: ");
            double side1 = scanner.nextDouble();
            System.out.print("Enter side 2: ");
            double side2 = scanner.nextDouble();
            System.out.print("Enter side 3: ");
            double side3 = scanner.nextDouble();
            checkTriangle(side1, side2, side3);
            System.out.println("Valid triangle");
        } catch (IllegalTriangleException e) {
            System.out.println(e.getMessage());
        }
    }

}
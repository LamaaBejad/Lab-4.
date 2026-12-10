import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("===== Shapes Menu =====");
            System.out.println("1. Circle");
            System.out.println("2. Rectangle");
            System.out.println("3. Triangle");
            System.out.println("4. Exit");
            System.out.print("Choose a shape: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter radius: ");
                    double radius = input.nextDouble();
                    Circle circle = new Circle(radius);
                    System.out.println("Radius: " + circle.getRadius());
                    System.out.printf("Area: %.2f%n", circle.calculateArea());
                    System.out.printf("Circumference: %.2f%n", circle.calculateCircumference());

                    System.out.print("Enter new radius: ");
                    circle.setRadius(input.nextDouble());
                    System.out.println("New Radius: " + circle.getRadius());
                    System.out.printf("New Area: %.2f%n", circle.calculateArea());
                    System.out.printf("New Circumference: %.2f%n", circle.calculateCircumference());
                    break;

                case 2:
                    System.out.print("Enter height: ");
                    double rHeight = input.nextDouble();
                    System.out.print("Enter width: ");
                    double width = input.nextDouble();
                    Rectangle rectangle = new Rectangle(rHeight, width);
                    System.out.println("Height: " + rectangle.getHeight());
                    System.out.println("Width: " + rectangle.getWidth());
                    System.out.printf("Area: %.2f%n", rectangle.calculateArea());
                    System.out.printf("Perimeter: %.2f%n", rectangle.calculateCircumference());

                    System.out.print("Enter new height: ");
                    rectangle.setHeight(input.nextDouble());
                    System.out.print("Enter new width: ");
                    rectangle.setWidth(input.nextDouble());
                    System.out.println("New Height: " + rectangle.getHeight());
                    System.out.println("New Width: " + rectangle.getWidth());
                    System.out.printf("New Area: %.2f%n", rectangle.calculateArea());
                    System.out.printf("New Perimeter: %.2f%n", rectangle.calculateCircumference());
                    break;

                case 3:
                    System.out.print("Enter height: ");
                    double tHeight = input.nextDouble();
                    System.out.print("Enter base: ");
                    double base = input.nextDouble();
                    Triangle triangle = new Triangle(tHeight, base);
                    System.out.println("Height: " + triangle.getHeight());
                    System.out.println("Base: " + triangle.getBase());
                    System.out.printf("Area: %.2f%n", triangle.calculateArea());
                    System.out.printf("Perimeter: %.2f%n", triangle.calculateCircumference());

                    System.out.print("Enter new height: ");
                    triangle.setHeight(input.nextDouble());
                    System.out.print("Enter new base: ");
                    triangle.setBase(input.nextDouble());
                    System.out.println("New Height: " + triangle.getHeight());
                    System.out.println("New Base: " + triangle.getBase());
                    System.out.printf("New Area: %.2f%n", triangle.calculateArea());
                    System.out.printf("New Perimeter: %.2f%n", triangle.calculateCircumference());
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 4);

    }
}

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);

        Rectangle r1 = new Rectangle();
        System.out.print("Width for first rectangle: ");
        r1.width = scanner.nextInt();
        System.out.print("Height for first rectangle: ");
        r1.height = scanner.nextInt();

        Rectangle r2 = new Rectangle(10, 4);

        System.out.println("Area of first rectangle: " + r1.area());
        r1.draw('#');

        System.out.println("Area of second rectangle: " + r2.area());
        r2.draw('*');
    }
}

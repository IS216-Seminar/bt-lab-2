import java.util.Scanner;
import models.Point;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Scanner scanner = new Scanner(System.in)) {
            Point a = new Point();
            System.out.println("Enter x: ");
            a.setX(scanner.nextDouble());
            scanner.nextLine();
            System.out.println("Enter y: ");
            a.setY(scanner.nextDouble());
            System.out.println(a);
        }
    }
}

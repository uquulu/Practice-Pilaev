import java.util.Scanner;

public class TriangleCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть сторону a: ");
        double a = scanner.nextDouble();
        System.out.print("Введіть сторону b: ");
        double b = scanner.nextDouble();
        System.out.print("Введіть сторону c: ");
        double c = scanner.nextDouble();

        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Трикутник існує.");

            if (a == b && b == c) {
                System.out.println("Трикутник рівносторонній.");
            } else if (a == b || a == c || b == c) {
                System.out.println("Трикутник рівнобедрений.");
            } else {
                System.out.println("Трикутник різносторонній.");
            }
        } else {
            System.out.println("Трикутник з такими сторонами не існує.");
        }
    }
}
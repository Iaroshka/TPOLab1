package Task1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            double x;

            if (args.length >= 1) {
                x = Double.parseDouble(args[0]);
            } else {
                System.out.print("Введите x: ");
                x = Double.parseDouble(scanner.nextLine());
            }

            double result = ArcsinFunction.arcsinFunction(x);

            if (Double.isNaN(x)) {
                System.out.println("x не должен быть NaN");
                return;
            }

            if (Double.isNaN(result)) {
                System.out.println("Не удалось вычислить arcsin(x)");
                return;
            }

            System.out.printf("arcsin(%.2f) = %.6f%n", x, result);

        } catch (NumberFormatException e) {
            System.out.println("Введите корректное число для x и целое число для n");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
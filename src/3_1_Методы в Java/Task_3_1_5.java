// Напишите две перегрузки статического метода square() для вычисления площади прямоугольника.
// В одном случае в метод передаются две стороны прямоугольника, а в другом - одна сторона квадрата (все - вещественные числа).
// В методе main() вводится сначала целое число:
// 1 означает, что нужно вычислить площадь квадрата. И затем следует ввод одного вещественного числа (стороны квадрата)
// 2 означает, что нужно вычислить площадь прямоугольника. Затем следует ввод двух сторон прямоугольника.
// Выводимую площадь нужно представить с двумя знаками после десятичной точки.

import java.util.Scanner;

class Task_3_1_5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int type = scan.nextInt();
        double square = 0;

        if (type == 1) {
            double a = scan.nextDouble();
            square = square(a);
        } else {
            double a = scan.nextDouble();
            double b = scan.nextDouble();
            square = square(a, b);
        }

        System.out.printf("%.2f", square);
    }

    static double square(double a, double b) {
        return a * b;
    }

    static double square(double a) {
        return a * a;
    }
}
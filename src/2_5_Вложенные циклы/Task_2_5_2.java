// Пользователь вводит высоту и ширину рамки через пробел. Нарисовать рамку из звездочек.
// Если вводятся некорректные данные (высота или ширина <= 0), то вывести "ERROR".
// P.S. Пустые места внутри рамки - это пробелы.

// ****
// *  *
// *  *
// *  *
// ****

import java.util.Scanner;

class Task_2_5_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int height = scan.nextInt();
        int width = scan.nextInt();

        if (height <= 0 || width <= 0) {
            System.out.print("ERROR");
            return;
        }

        int space = width - 2;

        for (int i = 1; i <= height; i++) {
            for (int j = 1; j <= width; j++) {
                if (i == 1 || i == height || j == 1 || j == width) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
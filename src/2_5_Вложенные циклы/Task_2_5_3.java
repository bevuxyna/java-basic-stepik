// Пользователь вводит высоту треугольника. Нарисовать треугольник из звездочек, как показано в примере теста.
// Если вводятся некорректные данные (высота <= 0), то вывести "ERROR".
//*****
// ****
//  ***
//   **
//    *

import java.util.Scanner;

class Task_2_5_3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int height = scan.nextInt();

        if (height <= 0) {
            System.out.print("ERROR");
            return;
        }

        int space = 0;

        for (int i = height; i > 0; i--) {
            for (int k = 1; k <= space; k++) {
                System.out.print(' ');
            }
            for (int j = 1; j <= height; j++) {
                System.out.print("*");
            }
            height = height - 1;
            space++;
            System.out.println();
        }
    }
}
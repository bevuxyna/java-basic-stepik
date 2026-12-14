// Пользователь вводит ширину треугольника. Нарисовать треугольник из звездочек, как показано в примерах теста.
// Если вводятся некорректные данные (ширина <= 0), то вывести "ERROR".
// Р.S. В конце каждой строки невидимых пробелов нет! (Перевод курсора сразу после звездочек).
//*******
// *****
//  ***
//   *

import java.util.Scanner;

class Task_2_5_4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int width = scan.nextInt();

        if (width <= 0) {
            System.out.print("ERROR");
            return;
        }

        int space = 0;

        for (int i = width; i > 0; i--) {
            for (int j = 1; j <= space; j++) {
                System.out.print(' ');
            }
            for (int k = 1; k <= width; k++) {
                System.out.print("*");
            }
            space++;
            width = width - 2;
            System.out.println();
        }
    }
}
// Пользователь вводит ширину треугольника (от 1 до 9). Изобразить треугольник числами, как показано в примере теста.
//55555
//4444
//333
//22
//1

import java.util.Scanner;

class Task_2_5_1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int width = scan.nextInt();

        for (int i = width; i > 0; i--) {
            for (int j = 1; j <= width; j++) {
                System.out.print(width);
            }
            width = width - 1;
            System.out.println();
        }
    }
}
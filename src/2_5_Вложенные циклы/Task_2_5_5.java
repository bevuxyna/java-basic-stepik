// Вывести на экран таблицу умножения от 1 до k.  Значение k (0<k<10) вводит пользователь.
// Элементы таблицы отделять знаком табуляции (знак табуляции должен быть также и в конце каждой строки).

import java.util.Scanner;

class Task_2_5_5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int k = scan.nextInt();

        for (int i = 1; i <= k; i++) {
            for (int j = 1; j <= k; j++) {
                System.out.print(i * j + "\t");
            }
            System.out.println();
        }
    }
}
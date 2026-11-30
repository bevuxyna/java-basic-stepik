// Напишите программу с использованием цикла (любого):
// Нужно вывести на экран горизонтальную или вертикальную линию из символов.
// Пользователь вводит через пробел: тип линии, количество символов и сам символ. Если тип линии 1, то следует вывести вертикальную линию,
// а если тип 2 - то горизонтальную.
// При неправильных исходных данных (тип линии, отличный от 1 или 2, либо отрицательном количестве символов) нужно вывести слово ERROR.
// P.S. Чтобы ввести символ, введите строку и возьмите ее нулевой символ: scan.next().charAt(0);

import java.util.Scanner;

class Task_2_3_7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int lineType = scan.nextInt();
        int amount = scan.nextInt();
        char symbol = scan.next().charAt(0);

        if ((lineType != 1 && lineType != 2) || amount <= 0) {
            System.out.println("ERROR");
            return;
        }

        for (int i = 1; i <= amount; i++) {
            if (lineType == 1) {
                System.out.println(symbol);
            } else {
                System.out.print(symbol);
            }
        }
    }
}
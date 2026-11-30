// Выполните задачу с использованием цикла do-while.
// Пользователь вводит целое число (контрольное число). А затем вводится произвольное количество положительных целых чисел.
// Признаком конца ввода является любое отрицательное число.
// Подсчитать во вводимой последовательности количество положительных делителей контрольного числа.

import java.util.Scanner;

class Task_2_3_5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int num = scan.nextInt();
        int count = 0;
        int n = scan.nextInt();

        do {
            if (num % n == 0) {
                count++;
            }
            n = scan.nextInt();
        } while (n > 0);

        System.out.println(count);
    }
}
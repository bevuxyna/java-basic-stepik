// Выполните задачу с использованием цикла for.
// Найти минимальное число в последовательности целых чисел.
// Пользователь вводит количество целых чисел, а затем сами числа через пробел.

import java.util.Scanner;

class Task_2_3_3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int count = scan.nextInt();
        int min = scan.nextInt();

        for (int i = 1; i < count; i++) {
            int currentNumber = scan.nextInt();

            if (currentNumber < min) {
                min = currentNumber;
            }
        }

        System.out.println(min);
    }
}

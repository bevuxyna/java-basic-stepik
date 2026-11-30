// Выполните задачу с использованием цикла while.
// Нужно найти произведение всех целых чисел в диапазоне, указанном пользователем.
// Пользователь вводит границы диапазона через пробел. При этом не всегда первое вводимое число меньше второго.
// Произведение чисел быстро растет, поэтому для него используйте переменную типа double.

import java.util.Scanner;

class Task_2_3_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int num1 = scan.nextInt();
        int num2 = scan.nextInt();
        int min = num1;
        int max = num2;

        if (num2 < num1) {
            min = num2;
            max = num1;
        }

        double result = max;

        while (min < max) {
            result = result * min;
            min++;
        }

        System.out.println(result);
    }
}
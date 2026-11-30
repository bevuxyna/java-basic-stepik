// Выполните задачу с использованием цикла do-while.
// Пользователь вводит произвольное целое число (оно может быть отрицательным). Найдите количество цифр в числе и сумму цифр.
// Выведите через пробел сначала количество, а потом сумму цифр.

import java.util.Scanner;

class Task_2_3_6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int num = Math.abs(scan.nextInt());
        int count = 0;
        int sum = 0;

        do {
            int digit = num % 10;
            sum += digit;
            count++;
            num = num / 10;
        } while (num != 0);


        System.out.println(count + " " + sum);
    }
}
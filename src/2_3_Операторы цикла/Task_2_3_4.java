// Выполните задачу с использованием цикла for.
// Найти сумму делителей целого положительного числа.
// Например, вводится число 12. Сумма его делителей: 1+2+3+4+6+12=28.

import java.util.Scanner;

class Task_2_3_4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int num = scan.nextInt();
        int sum = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                sum += i;
            }
        }

        System.out.println(sum);
    }
}
// Пользователь вводит два целых числа (границы отрезка числовой оси). Границы могут быть введены некорректно
// (первое число больше второго). В этом случае нужно границы переставить местами. Т.е. перебор должен быть всегда от меньшего к большему.
// Найти в данном отрезке первое число с максимальной суммой цифр. Для отрицательного числа при расчете суммы цифр знак не учитывается.
// Например, сумма цифр -324 равна 9.

import java.util.Scanner;

class Task_2_5_6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int left = scan.nextInt();
        int right = scan.nextInt();
        int min = left;
        int max = right;
        int sum = 0;

        if (right < left) {
            min = right;
            max = left;
        }

        int bestNumber = min;
        int maxSum = -1;

        for (int i = min; i <= max; i++) {
            int n = i;
            int currentSum = 0;

            if (n < 0) {
                n = -n;
            }

            while (n > 0) {
                currentSum += n % 10;
                n /= 10;
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                bestNumber = i;
            }
        }

        System.out.println(bestNumber);
    }
}
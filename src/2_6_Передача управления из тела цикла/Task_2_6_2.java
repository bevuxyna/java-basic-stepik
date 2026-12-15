// Выведите все простые числа в заданном диапазоне (включая его границы).
// Границы диапазона вводит пользователь через пробел (положительные целые числа).
// Если в заданном диапазоне нет простых чисел, то не должно быть выведено ничего (пустой результат)

import java.util.Scanner;

class Task_2_6_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int left = scan.nextInt();
        int right = scan.nextInt();

        for (int i = left; i <= right; i++) {
            if (i < 2) {
                continue;
            }

            boolean isPrime = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(i + " ");
            }
        }
    }
}
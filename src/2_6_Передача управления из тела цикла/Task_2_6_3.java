// Выведите первое составное число в заданном диапазоне. Составным называется число, у которого более двух делителей.
// (т.е. оно делится на единицу, на себя и еще на что-то). Единица не является ни простым, ни составным числом!)
// Пользователь вводит границы диапазона через пробел (положительные целые числа). Границы диапазона могут быть некорректны
// (первое число больше второго). В этом случае все равно происходит поиск, как для корректных границ.
// Если в заданном диапазоне нет таких чисел, то нужно вывести "NO".

import java.util.Scanner;

class Task_2_6_3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int left = scan.nextInt();
        int right = scan.nextInt();

        if (left > right) {
            int temp = left;
            left = right;
            right = temp;
        }

        for (int i = left; i <= right; i++) {
            if (i < 4) continue;

            boolean isComposite = false;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isComposite = true;
                    break;
                }
            }

            if (isComposite) {
                System.out.println(i);
                return;
            }
        }

        System.out.println("NO");
    }
}
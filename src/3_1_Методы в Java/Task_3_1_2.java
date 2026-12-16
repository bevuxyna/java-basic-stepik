// Напишите статический метод simpleInRange(), который подсчитывает количество простых чисел в заданном диапазоне.
// Если границы диапазона введены неверно (первое число больше второго), то в методе нужно их переставить местами.

import java.util.Scanner;

class Task_3_1_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int kol = simpleInRange(a, b);
        System.out.println(kol);
    }

    static boolean isPrime(int number) {
        if (number <= 0 || number == 1) {
            return false;
        }

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    static int simpleInRange(int a, int b) {
        int count = 0;
        int left = a;
        int right = b;

        if (b < a) {
            left = b;
            right = a;
        }

        for (int i = left; i <= right; i++) {
            if (isPrime(i)) {
                count++;
            }
        }

        return count;
    }
}
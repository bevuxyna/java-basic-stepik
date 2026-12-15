// Пользователь вводит целое неотрицательное число. Найти сумму его четных делителей (не включая его самого).

import java.util.Scanner;

class Task_2_6_4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        int sum = 0;

        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0 && i % 2 == 0) {
                sum += i;
            }
        }

        System.out.println(sum);
    }
}
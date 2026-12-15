// Пользователь вводит целое неотрицательное число. Нужно вывести "YES", если это число простое и "NO", если оно простым не является.
// Простым называется число, которое делится нацело только на единицу и на себя. Единица не является простым числом.

import java.util.Scanner;

class Task_2_6_1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();

        if (number == 1) {
            System.out.print("NO");
            return;
        }

        boolean isSimple = true;

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                isSimple = false;
                break;
            }
        }

        if (isSimple) {
            System.out.print("YES");
        } else {
            System.out.print("NO");
        }
    }
}
// Напишите статический  метод printDivider(), который выводит все делители натурального числа через пробел
// (включая единицу и само число). Метод не возвращает никакого значения!

import java.util.Scanner;

class Task_3_1_3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        printDivider(number);
    }

    public static void printDivider(int number) {
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                System.out.print(i + " ");
            }
        }
    }
}
// Напишите статический метод maxNumberDivider(), который в заданном диапазоне находит первое число с наибольшим количеством делителей.

import java.util.Scanner;

class Task_3_1_4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int max = maxNumberDivider(a, b);
        System.out.println(max);
    }

    // подсчёт количества делителей числа
    public static int countDividers(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }
        return count;
    }

    // поиск первого числа с наибольшим количеством делителей
    public static int maxNumberDivider(int a, int b) {
        int bestNumber = a;
        int maxCount = countDividers(a);

        for (int i = a + 1; i <= b; i++) {
            int currentCount = countDividers(i);
            if (currentCount > maxCount) {
                maxCount = currentCount;
                bestNumber = i;
            }
        }

        return bestNumber;
    }
}
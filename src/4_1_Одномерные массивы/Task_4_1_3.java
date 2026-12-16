// Массив целых неотрицательных чисел вводится с консоли. Сначала пользователь вводит количество элементов массива, а потом сами элементы.
// Найти последний минимальный элемент и заменить его  на -1.
// Преобразованный массив вывести на консоль, отделяя элементы пробелами.

import java.util.Scanner;

class Task_4_1_3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }

        int minIndex = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] <= arr[minIndex]) {
                minIndex = i;
            }
        }

        arr[minIndex] = -1;

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
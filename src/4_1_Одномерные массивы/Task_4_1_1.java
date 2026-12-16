// Массив из целых чисел заполнить случайными значениями от -5 до 5 (включая обе границы)
// Пользователь вводит размер массива, а затем начальное значение генератора случайных чисел.
// Вывести исходный массив на консоль в одной строке, разделяя элементы пробелами.
// Пробел должен быть в том числе и после последнего элемента массива.
// Найти сумму положительных элементов массива и произведение отрицательных элементов.
// Произведение быстро растет, поэтому оно должно иметь тип double.
// С новой строки вывести результаты программы через пробел (сначала сумму, а потом произведение).

import java.util.Scanner;
import java.util.Random;

class Task_4_1_1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int length = scan.nextInt();
        int base = scan.nextInt();
        int[] arr = new int[length];
        Random rand = new Random(base);

        int sum = 0;
        double comp = 1;

        for (int i = 0; i < length; i++) {
            arr[i] = rand.nextInt(-5, 6);
            System.out.print(arr[i] + " ");

            if (arr[i] >= 0) {
                sum += arr[i];
            } else {
                comp *= arr[i];
            }
        }

        System.out.println();
        System.out.println(sum + " " + comp);
    }
}
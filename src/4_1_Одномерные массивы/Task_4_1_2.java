// Массив из вещественных чисел типа double заполнить случайными значениями от 0 до 5 (не включая).
// Пользователь вводит размер массива, а затем начальное значение генератора случайных чисел.
// Вывести исходный массив на консоль в одной строке, разделяя элементы пробелами.
// Пробел должен быть в том числе и после последнего элемента массива.
// Найти среднее арифметическое элементов массива и вывести его с новой строки.
// Заменить все элементы больше среднего его значением.
// C новой строки вывести преобразованный массив. Элементы отделяются пробелами.

import java.util.Scanner;
import java.util.Random;

class Task_4_1_2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int length = scan.nextInt();
        int base = scan.nextInt();

        double[] arr = new double[length];
        Random rand = new Random(base);

        double sum = 0;

        for (int i = 0; i < length; i++) {
            arr[i] = rand.nextDouble() * 5.0;
            System.out.printf("%.2f ", arr[i]);
            sum += arr[i];
        }

        double mid = sum / length;

        System.out.println();
        System.out.printf("%.2f%n", mid);

        for (int i = 0; i < length; i++) {
            if (arr[i] > mid) {
                arr[i] = mid;
            }
            System.out.printf("%.2f ", arr[i]);
        }
        System.out.println();
    }
}
// Требуется найти среднюю оценку за экзамен для группы студентов. Заранее число студентов группы неизвестно.
// Оценки вводятся с клавиатуры до тех пор, пока не будет введено отрицательное число.
// Результат должен быть округлен до одного знака после десятичной точки.

import java.util.Scanner;

class Task_2_4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int grade, k = 0, sum = 0;

        while (true) {
            grade = scan.nextInt();
            if (grade < 0) break;
            sum += grade;
            k++;
        }
        scan.close();

        if (k > 0) {
            double sred = (double) sum / k;
            sred = Math.round(sred * 10) / 10.0;
            System.out.printf("%.1f%n", sred);
        } else {
            System.out.println("No data");
        }
    }
}
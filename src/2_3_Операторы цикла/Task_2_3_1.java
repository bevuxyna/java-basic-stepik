// Выполните задачу с использованием цикла while.
// Пользователь вводит 10 оценок ученика (в 10-балльной системе).
// Нужно подсчитать, сколько среди них неудовлетворительных оценок (менее 4 баллов)

import java.util.Scanner;

class Task_2_3_1 {
    static final int N = 10; // макс. кол-во оценок

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int mark;
        int count = 0; // счетчик введенных оценок
        int badMarks = 0;

        while (count < N) {
            mark = scan.nextInt();
            count++;
            if (mark < 4) {
                badMarks++;
            }
        }

        System.out.println(badMarks);
    }
}
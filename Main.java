import java.util.Scanner;

public class Main {
    static Integer findMajority(int[] numbers) {
        int candidate = 0;
        int count = 0;

        // Разные числа взаимно исключают друг друга
        for (int number : numbers) {
            if (count == 0) {
                candidate = number;
            }
            if (number == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Проверяем, встречается ли кандидат больше чем в половине массива
        int frequency = 0;
        for (int number : numbers) {
            if (number == candidate) {
                frequency++;
            }
        }

        if (frequency > numbers.length / 2) {
            return candidate;
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        if (!input.hasNextInt()) {
            System.out.println("Размер должен быть целым числом");
            return;
        }
        int size = input.nextInt();
        if (size < 0) {
            System.out.println("Размер не может быть отрицательным");
            return;
        }

        int[] numbers = new int[size];
        System.out.println("Введите элементы массива:");
        for (int i = 0; i < size; i++) {
            if (!input.hasNextInt()) {
                System.out.println("Нужно ввести " + size + " целых чисел");
                return;
            }
            numbers[i] = input.nextInt();
        }

        Integer result = findMajority(numbers);
        if (result == null) {
            System.out.println("Мажоритарного числа нет");
        } else {
            System.out.println("Мажоритарное число: " + result);
        }
    }
}

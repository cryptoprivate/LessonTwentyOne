package Tasks.TaskThree;

import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class TaskThree {

    public static void main() {
        // Лямбда, возвращающая целое число в интервале от 1 до 100
        // Укажите правильный тип данных для переменной randomInt
        Supplier<Integer> randomInt = () -> ThreadLocalRandom.current().nextInt(1, 101);
        // Лямбда, проверяющая, является ли число простым
        // Укажите правильный тип данных для переменной isPrime
        Predicate<Integer> isPrime = number -> {
            int count = 0;
            for (int i = 1; i <= number; i++) {
                if (number % i == 0) {
                    count++;
                }
            }
            return count == 2;
        };

        // Лямбда, принимающая два аргумента (целое число и строку) и выводящая сообщение
        // укажите правильные параметры типа для BiConsumer
        BiConsumer<Integer, String> outputConsumer =
                (num, str) -> System.out.println("Число " + num + " " + str);

        // Используем созданные лямбды
        for (int i = 0; i < 10; i++) {
            Integer number = randomInt.get();  // получаем случайное целое число

            if (isPrime.test(number)) {
                outputConsumer.accept(number, "является простым.");
            } else {
                outputConsumer.accept(number, "не является простым.");
            }
        }
    }
}
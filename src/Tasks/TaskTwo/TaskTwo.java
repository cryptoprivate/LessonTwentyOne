package Tasks.TaskTwo;

public class TaskTwo {

    public static void main() {
        // сохраните лямбду в переменную
        // лямбда должна складывать два целых числа
        Summator summator = (n1, n2) -> n1 + n2;
        // допишите код, использующий лямбду
        System.out.println("Сумма 23 и 65 равна " + summator.sum(23, 65));
    }
}

package Tasks.TaskOne;

import java.util.function.BiFunction;

public class TaskOne {

    public static void main() {
        BiFunction<Integer, Integer, Integer> plusOperation = getOperation("+");
        BiFunction<Integer, Integer, Integer> divideOperation = getOperation("/");
        BiFunction<Integer, Integer, Integer> minOperation = getOperation("min");
        BiFunction<Integer, Integer, Integer> maxOperation = getOperation("max");

        System.out.println(plusOperation.apply(5, 11));   // 16
        System.out.println(divideOperation.apply(12, 3)); // 4
        System.out.println(minOperation.apply(15, 7));    // 7
        System.out.println(maxOperation.apply(15, 7));    // 15
    }

    private static BiFunction<Integer, Integer, Integer> getOperation(String sign) {
        switch (sign) {
            case "+": return (value1, value2) -> value1 + value2;
            case "-": return (value1, value2) -> value1 - value2;
            case "*": return (value1, value2) -> value1 * value2;
            case "/": return (value1, value2) -> value1 / value2;
            case "min": return (value1, value2) -> Math.min(value1, value2);
            case "max": return (value1, value2) -> Math.max(value1, value2);

            default:
                throw new IllegalArgumentException("Неизвестная операция");
        }
    }
}

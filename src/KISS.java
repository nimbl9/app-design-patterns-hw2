import java.util.*;

class NumberProcessor {
    public void ProcessNumbers(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            System.out.println("массив пустой или не задан");
            System.out.println("========================");
            return;
        }

        System.out.println("положительные числа без сортировки:");
        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
        System.out.println("========================");
    }
}

class NumberProcessors {
    public void PrintPositiveNumbers(int[] numbers) {
        List<Integer> positives = new ArrayList<>();
        for (int number : numbers) {
            if (number > 0) {
                positives.add(number);
            }
        }
        Collections.sort(positives);

        System.out.println("положительные числа по возрастанию:");
        for (int number : positives) {
            System.out.println(number);
        }
        System.out.println("========================");
    }
}

class Calculator {
    public int Divide(int a, int b) {
        if (b == 0) {
            System.out.println("делить на ноль нельзя");
            System.out.println("========================");
            return 0;
        }
        int result = a / b;
        System.out.println("результат деления: " + result);
        System.out.println("========================");
        return result;
    }
}
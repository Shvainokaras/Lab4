
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public Main() {
    }

    public static void main(String[] args) {
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА №4");

        task11();
        task12();
        task23();
        task31();
        task32();
        task33();
        task34();

        System.out.println("\nВсе задания выполнены.");
    }

    private static void task11() {
        System.out.println("\n1.1 Обобщённая коробка");

        Box<Integer> box = new Box<>();
        box.put(3);

        System.out.println(box);

        takeInteger(box);

        System.out.println("Состояние коробки после извлечения: " + box);
    }

    private static void takeInteger(Box<Integer> box) {
        Integer number = box.get();
        System.out.println("Извлечённое число: " + number);
    }

    private static void task12() {
        System.out.println("\n1.2 Без null");

        Storage<Integer> firstNumber = new Storage<>(null);
        Storage<Integer> secondNumber = new Storage<>(99);
        Storage<String> firstString = new Storage<>(null);
        Storage<String> secondString = new Storage<>("hello");

        printStorage(firstNumber, 0);
        printStorage(secondNumber, -1);
        printStorage(firstString, "default");
        printStorage(secondString, "hello world");
    }

    private static <T> void printStorage(Storage<T> storage, T alternative) {
        System.out.println(storage.getOrDefault(alternative));
    }

    private static void task23() {
        System.out.println("\n2.3 Начало отсчёта");

        int x = readInt("Введите координату X: ");
        int y = readInt("Введите координату Y: ");
        int z = readInt("Введите координату Z: ");

        Box<Point3D> firstBox = new Box<>();
        Box<Point> secondBox = new Box<>();
        Box<Object> thirdBox = new Box<>();

        putPoint(firstBox, x, y, z);
        putPoint(secondBox, x, y, z);
        putPoint(thirdBox, x, y, z);

        System.out.println("Коробка Point3D: " + firstBox.get());
        System.out.println("Коробка Point: " + secondBox.get());
        System.out.println("Коробка Object: " + thirdBox.get());
    }

    private static void putPoint(Box<? super Point3D> box, int x, int y, int z) {
        box.put(new Point3D(x, y, z));
    }

    private static void task31() {
        System.out.println("\n3.1 Функция");

        System.out.println("\n1. Длина строк");
        List<String> strings = readStringList(3);
        List<Integer> lengths = transform(strings, String::length);
        System.out.println("Результат: " + lengths);

        System.out.println("\n2. Замена отрицательных чисел положительными");
        List<Integer> numbers = readIntegerList(3);
        List<Integer> absoluteNumbers = transform(numbers, number -> number < 0 ? -number : number);
        System.out.println("Результат: " + absoluteNumbers);

        System.out.println("\n3. Максимальные значения массивов");
        List<int[]> arrays = readIntArrays();
        List<Integer> maximums = transform(arrays, array -> {
            int max = array[0];

            for (int number : array) {
                if (number > max) {
                    max = number;
                }
            }

            return max;
        });
        System.out.println("Результат: " + maximums);
    }

    private static <T, P> List<P> transform(
            List<T> source,
            Function<? super T, ? extends P> function) {

        List<P> result = new ArrayList<>();

        for (T value : source) {
            result.add(function.apply(value));
        }

        return result;
    }

    private static void task32() {
        System.out.println("\n3.2 Фильтр");

        System.out.println("\n1. Строки длиной не менее трёх символов");
        List<String> strings = readStringList(3);
        List<String> filteredStrings = filter(strings, text -> text.length() >= 3);
        System.out.println("Результат: " + filteredStrings);

        System.out.println("\n2. Удаление положительных чисел");
        List<Integer> numbers = readIntegerList(3);
        List<Integer> filteredNumbers = filter(numbers, number -> number <= 0);
        System.out.println("Результат: " + filteredNumbers);

        System.out.println("\n3. Массивы без положительных элементов");
        List<int[]> arrays = readIntArrays();

        List<int[]> filteredArrays = filter(arrays, array -> {
            for (int number : array) {
                if (number > 0) {
                    return false;
                }
            }

            return true;
        });

        System.out.println("Подходящие массивы:");
        for (int[] array : filteredArrays) {
            System.out.println(java.util.Arrays.toString(array));
        }
    }

    private static <T> List<T> filter(
            List<T> source,
            Predicate<? super T> condition) {

        List<T> result = new ArrayList<>();

        for (T value : source) {
            if (condition.test(value)) {
                result.add(value);
            }
        }

        return result;
    }

    private static void task33() {
        System.out.println("\n3.3 Сокращение");

        System.out.println("\n1. Объединение строк");
        List<String> strings = readStringList(3);
        String text = reduce(strings, "", (result, value) -> result + value);
        System.out.println("Результат: " + text);

        System.out.println("\n2. Сумма чисел");
        List<Integer> numbers = readIntegerList(3);
        Integer sum = reduce(numbers, 0, Integer::sum);
        System.out.println("Результат: " + sum);

        System.out.println("\n3. Общее количество элементов во вложенных списках");
        List<int[]> arrays = readIntArrays();
        List<List<Integer>> nestedLists = new ArrayList<>();

        for (int[] array : arrays) {
            List<Integer> list = new ArrayList<>();

            for (int number : array) {
                list.add(number);
            }

            nestedLists.add(list);
        }

        Integer count = reduce(
                nestedLists,
                0,
                (result, list) -> result + list.size()
        );

        System.out.println("Результат: " + count);

        System.out.println("\nПроверка сокращения пустого списка:");
        List<Integer> emptyList = new ArrayList<>();
        System.out.println("Результат: " + reduce(emptyList, 0, Integer::sum));
    }

    private static <T, P> P reduce(
            List<T> source,
            P initialValue,
            BiFunction<P, ? super T, P> function) {

        P result = initialValue;

        for (T value : source) {
            result = function.apply(result, value);
        }

        return result;
    }

    private static void task34() {
        System.out.println("\n3.4 Коллекционирование");

        System.out.println("\n1. Разделение чисел на положительные и отрицательные");
        List<Integer> numbers = readIntegerList(3);

        List<List<Integer>> numberGroups = collect(
                numbers,
                () -> {
                    List<List<Integer>> groups = new ArrayList<>();
                    groups.add(new ArrayList<>());
                    groups.add(new ArrayList<>());
                    return groups;
                },
                (groups, number) -> {
                    if (number > 0) {
                        groups.get(0).add(number);
                    } else if (number < 0) {
                        groups.get(1).add(number);
                    }
                }
        );

        System.out.println("Положительные: " + numberGroups.get(0));
        System.out.println("Отрицательные: " + numberGroups.get(1));

        System.out.println("\n2. Группировка строк по длине");
        List<String> strings = readStringList(4);

        List<List<String>> stringGroups = collect(
                strings,
                ArrayList::new,
                (groups, text) -> {
                    List<String> matchingGroup = null;

                    for (List<String> group : groups) {
                        if (group.get(0).length() == text.length()) {
                            matchingGroup = group;
                            break;
                        }
                    }

                    if (matchingGroup == null) {
                        matchingGroup = new ArrayList<>();
                        groups.add(matchingGroup);
                    }

                    matchingGroup.add(text);
                }
        );

        for (List<String> group : stringGroups) {
            System.out.println("Длина " + group.get(0).length() + ": " + group);
        }

        System.out.println("\n3. Удаление повторяющихся строк");
        List<String> repeatedStrings = readStringList(4);

        Set<String> uniqueStrings = collect(
                repeatedStrings,
                HashSet::new,
                Set::add
        );

        System.out.println("Результат: " + uniqueStrings);
    }

    private static <T, P, C extends Collection<P>> C collect(
            List<T> source,
            Supplier<C> collectionFactory,
            BiConsumer<C, ? super T> transfer) {

        C result = collectionFactory.get();

        for (T value : source) {
            transfer.accept(result, value);
        }

        return result;
    }

    private static String readString(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine();

            if (!value.trim().isEmpty()) {
                return value;
            }

            System.out.println("Ошибка! Строка не должна быть пустой.");
        }
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }

    private static List<String> readStringList(int count) {
        List<String> result = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            result.add(readString("Введите строку " + (i + 1) + ": "));
        }

        return result;
    }

    private static List<Integer> readIntegerList(int count) {
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            result.add(readInt("Введите число " + (i + 1) + ": "));
        }

        return result;
    }

    private static List<int[]> readIntArrays() {
        int count = readInt("Введите количество массивов: ");

        while (count <= 0) {
            System.out.println("Количество массивов должно быть больше нуля.");
            count = readInt("Введите количество массивов: ");
        }

        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            System.out.println("Массив " + (i + 1));
            int length = readInt("Введите количество элементов: ");

            while (length <= 0) {
                System.out.println("Массив должен содержать хотя бы один элемент.");
                length = readInt("Введите количество элементов: ");
            }

            int[] array = new int[length];

            for (int j = 0; j < length; j++) {
                array[j] = readInt("Элемент " + (j + 1) + ": ");
            }

            result.add(array);
        }

        return result;
    }

}

class Box<T> {
    private T value;
    private boolean filled;

    public Box() {
        this.value = null;
        this.filled = false;
    }

    public void put(T value) {
        if (filled) {
            throw new IllegalStateException("Коробка уже заполнена");
        }

        this.value = value;
        this.filled = true;
    }

    public T get() {
        if (!filled) {
            return null;
        }

        T result = value;
        value = null;
        filled = false;

        return result;
    }

    public boolean isEmpty() {
        return !filled;
    }

    @Override
    public String toString() {
        return filled ? "Коробка содержит: " + value : "Коробка пуста";
    }
}

class Storage<T> {
    private final T value;

    public Storage(T value) {
        this.value = value;
    }

    public T getOrDefault(T alternative) {
        return value == null ? alternative : value;
    }

    @Override
    public String toString() {
        return "Хранилище: " + value;
    }
}

class Point {
    private final int x;
    private final int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public String toString() {
        return "{" + x + ";" + y + "}";
    }
}

class Point3D extends Point {
    private final int z;

    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public int getZ() {
        return z;
    }

    @Override
    public String toString() {
        return "{" + getX() + ";" + getY() + ";" + z + "}";
    }
}

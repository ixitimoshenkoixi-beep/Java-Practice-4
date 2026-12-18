import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Головний клас програми для керування предметами одягу.
 * Реалізує консольне меню та обробку помилок введення.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Clothes> clothesList = new ArrayList<>();

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n========== МЕНЮ ==========");
            System.out.println("1. Створити новий об'єкт");
            System.out.println("2. Вивести всі об'єкти");
            System.out.println("3. Завершити роботу");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createClothes();
                    break;
                case "2":
                    displayClothes();
                    break;
                case "3":
                    running = false;
                    System.out.println("Програму завершено.");
                    break;
                default:
                    System.out.println(
                            "Помилка! Виберіть пункт меню від 1 до 3."
                    );
            }
        }

        scanner.close();
    }

    /**
     * Створює новий об'єкт одягу з перевіркою введених даних.
     */
    private static void createClothes() {
        try {
            System.out.println("\n--- Створення предмета одягу ---");

            String name = readText("Назва: ");
            String type = readText("Тип: ");
            String size = readText("Розмір: ");
            double price = readDouble("Ціна: ");
            String color = readText("Колір: ");
            String brand = readText("Бренд: ");
            String material = readText("Матеріал: ");
            int quantity = readInt("Кількість: ");
            boolean available = readBoolean("Є в наявності (так/ні): ");

            Clothes clothes = new Clothes(
                    name, type, size, price, color,
                    brand, material, quantity, available
            );

            clothesList.add(clothes);

            System.out.println("Предмет одягу успішно створено!");

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка створення: " + e.getMessage());
        }
    }

    /**
     * Зчитує непорожній текстовий рядок.
     *
     * @param message повідомлення користувачу
     * @return введений текст
     */
    private static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Помилка! Поле не може бути порожнім.");
        }
    }

    /**
     * Зчитує додатне числове значення ціни.
     *
     * @param message повідомлення користувачу
     * @return ціна
     */
    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            try {
                double number = Double.parseDouble(
                        value.replace(',', '.')
                );

                if (Double.isFinite(number) && number > 0) {
                    return number;
                }

                System.out.println(
                        "Помилка! Ціна повинна бути додатною."
                );

            } catch (NumberFormatException e) {
                System.out.println(
                        "Помилка! Введіть числове значення."
                );
            }
        }
    }

    /**
     * Зчитує ціле невід'ємне число.
     *
     * @param message повідомлення користувачу
     * @return ціле число
     */
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim();

            try {
                int number = Integer.parseInt(value);

                if (number >= 0) {
                    return number;
                }

                System.out.println(
                        "Помилка! Кількість не може бути від'ємною."
                );

            } catch (NumberFormatException e) {
                System.out.println(
                        "Помилка! Введіть ціле число."
                );
            }
        }
    }

    /**
     * Зчитує логічне значення наявності товару.
     *
     * @param message повідомлення користувачу
     * @return true або false
     */
    private static boolean readBoolean(String message) {
        while (true) {
            System.out.print(message);
            String value = scanner.nextLine().trim().toLowerCase();

            if (value.equals("так")) {
                return true;
            }

            if (value.equals("ні")) {
                return false;
            }

            System.out.println(
                    "Помилка! Введіть 'так' або 'ні'."
            );
        }
    }

    /**
     * Виводить інформацію про всі створені предмети одягу.
     */
    private static void displayClothes() {
        if (clothesList.isEmpty()) {
            System.out.println("Список одягу порожній.");
            return;
        }

        System.out.println("\n========== СПИСОК ОДЯГУ ==========");

        for (int i = 0; i < clothesList.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + clothesList.get(i)
            );
        }
    }
}


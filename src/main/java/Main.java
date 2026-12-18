import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Головний клас програми для керування предметами одягу.
 * Реалізує консольне меню, створення та копіювання об'єктів.
 */
public class Main {
    /**
     * Приватний конструктор для заборони створення екземплярів
     * головного класу програми.
     */
    private Main() {
    }

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Clothes> clothesList = new ArrayList<>();
    private static final List<ClothingCategory> categoryList =
            new ArrayList<>();

    private static final ClothingStore store = new ClothingStore();

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("ПРАКТИЧНА РОБОТА №6");
        System.out.println("Класи, статичні члени, агрегація, enum");
        System.out.println("======================================");

        boolean running = true;

        while (running) {
            System.out.println("\n========== МЕНЮ ==========");
            System.out.println("1. Створити новий об'єкт");
            System.out.println("2. Вивести всі об'єкти");
            System.out.println("3. Створити копію останнього об'єкта");
            System.out.println("4. Показати кількість об'єктів");
            System.out.println("5. Завершити роботу");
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
                    copyLastClothes();
                    break;
                case "4":
                    displayObjectCount();
                    break;
                case "5":
                    running = false;
                    System.out.println("Програму завершено.");
                    break;
                default:
                    System.out.println(
                            "Помилка! Виберіть пункт меню від 1 до 5."
                    );
            }
        }

        scanner.close();
    }

    /**
     * Створює новий об'єкт одягу.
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

            ClothingCategory category = readCategory();

            Clothes clothes = new Clothes(
                    name, type, size, price, color,
                    brand, material, quantity, available
            );

            clothesList.add(clothes);
            categoryList.add(category);
            store.addClothes(category, clothes);

            System.out.println("Предмет одягу успішно створено!");

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка створення: " + e.getMessage());
        }
    }

    /**
     * Створює копію останнього доданого об'єкта.
     */
    private static void copyLastClothes() {
        if (clothesList.isEmpty()) {
            System.out.println("Немає об'єктів для копіювання.");
            return;
        }

        try {
            int lastIndex = clothesList.size() - 1;

            Clothes original = clothesList.get(lastIndex);
            ClothingCategory category = categoryList.get(lastIndex);

            Clothes copy = new Clothes(original);

            clothesList.add(copy);
            categoryList.add(category);
            store.addClothes(category, copy);

            System.out.println("Копію об'єкта успішно створено!");
            System.out.println(copy);

        } catch (IllegalArgumentException e) {
            System.out.println("Помилка копіювання: " + e.getMessage());
        }
    }

    /**
     * Виводить усі товари за категоріями.
     */
    private static void displayClothes() {
        if (store.getClothesCount() == 0) {
            System.out.println("Список одягу порожній.");
            return;
        }

        System.out.println("\n========== СПИСОК ОДЯГУ ==========");

        for (ClothingCategory category : ClothingCategory.values()) {
            List<Clothes> items = store.getClothesByCategory(category);

            if (!items.isEmpty()) {
                System.out.println(
                        "\nКатегорія: " + category.getDescription()
                );

                for (int i = 0; i < items.size(); i++) {
                    System.out.println(
                            (i + 1) + ". " + items.get(i)
                    );
                }
            }
        }

        System.out.println(
                "\nЗагальна кількість товарів у магазині: "
                        + store.getClothesCount()
        );
    }

    /**
     * Виводить кількість створених об'єктів.
     * Демонструє використання статичного методу.
     */
    private static void displayObjectCount() {
        System.out.println(
                "Кількість створених об'єктів Clothes: "
                        + Clothes.getObjectCount()
        );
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
     * Зчитує категорію товару через перелік enum.
     *
     * @return вибрана категорія
     */
    private static ClothingCategory readCategory() {
        ClothingCategory[] categories = ClothingCategory.values();

        while (true) {
            System.out.println("\nВиберіть категорію одягу:");

            for (int i = 0; i < categories.length; i++) {
                System.out.println(
                        (i + 1) + ". "
                                + categories[i].getDescription()
                );
            }

            System.out.print("Ваш вибір: ");
            String value = scanner.nextLine().trim();

            try {
                int choice = Integer.parseInt(value);

                if (choice >= 1 && choice <= categories.length) {
                    return categories[choice - 1];
                }

            } catch (NumberFormatException e) {
                // Повідомлення про помилку виводиться нижче.
            }

            System.out.println(
                    "Помилка! Виберіть номер зі списку."
            );
        }
    }
}

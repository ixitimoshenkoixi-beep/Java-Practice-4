import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Головний клас програми для роботи з одягом.
 * Демонструє наслідування та поліморфізм.
 */
public class Main {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Єдиний список для базових і дочірніх об'єктів.
     */
    private final List<Clothes> clothesList = new ArrayList<>();

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        Main application = new Main();
        application.run();
    }

    /**
     * Запускає головне меню програми.
     */
    public void run() {
        boolean running = true;

        System.out.println("ПРАКТИЧНА РОБОТА №7");
        System.out.println("Наслідування, поліморфізм, колекції");

        while (running) {
            System.out.println("\n========== МЕНЮ ==========");
            System.out.println("1. Створити звичайний об'єкт Clothes");
            System.out.println("2. Створити штани (Pants)");
            System.out.println("3. Створити сорочку (Shirts)");
            System.out.println("4. Вивести всі об'єкти");
            System.out.println("5. Завершити роботу");
            System.out.println("==========================");

            int choice = readInt("Ваш вибір: ", 1, 5);

            switch (choice) {
                case 1:
                    createClothes();
                    break;
                case 2:
                    createPants();
                    break;
                case 3:
                    createShirts();
                    break;
                case 4:
                    displayAllClothes();
                    break;
                case 5:
                    running = false;
                    System.out.println("Роботу програми завершено.");
                    break;
                default:
                    System.out.println("Невідомий пункт меню.");
            }
        }

        scanner.close();
    }

    /**
     * Створює звичайний об'єкт базового класу Clothes.
     */
    private void createClothes() {
        try {
            System.out.println("\nСтворення звичайного одягу:");

            String name = readText("Назва: ");
            String type = readText("Тип: ");
            String size = readText("Розмір: ");
            double price = readDouble("Ціна: ");
            String color = readText("Колір: ");
            String brand = readText("Бренд: ");
            String material = readText("Матеріал: ");
            int quantity = readInt("Кількість: ", 0, Integer.MAX_VALUE);
            boolean available = readYesNo("Є в наявності? (так/ні): ");

            Clothes clothes = new Clothes(
                    name, type, size, price, color,
                    brand, material, quantity, available
            );

            clothesList.add(clothes);

            System.out.println("Об'єкт Clothes успішно створено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює об'єкт дочірнього класу Pants.
     */
    private void createPants() {
        try {
            System.out.println("\nСтворення штанів:");

            String name = readText("Назва: ");
            String size = readText("Розмір: ");
            double price = readDouble("Ціна: ");
            String color = readText("Колір: ");
            String brand = readText("Бренд: ");
            String material = readText("Матеріал: ");
            int quantity = readInt("Кількість: ", 0, Integer.MAX_VALUE);
            boolean available = readYesNo("Є в наявності? (так/ні): ");
            int waistSize = readInt("Обхват талії (см): ", 1, 300);
            int length = readInt("Довжина (см): ", 1, 300);

            Pants pants = new Pants(
                    name, size, price, color, brand, material,
                    quantity, available, waistSize, length
            );

            clothesList.add(pants);

            System.out.println("Об'єкт Pants успішно створено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює об'єкт дочірнього класу Shirts.
     */
    private void createShirts() {
        try {
            System.out.println("\nСтворення сорочки:");

            String name = readText("Назва: ");
            String size = readText("Розмір: ");
            double price = readDouble("Ціна: ");
            String color = readText("Колір: ");
            String brand = readText("Бренд: ");
            String material = readText("Матеріал: ");
            int quantity = readInt("Кількість: ", 0, Integer.MAX_VALUE);
            boolean available = readYesNo("Є в наявності? (так/ні): ");
            int sleeveLength = readInt("Довжина рукава (см): ", 1, 300);
            int collarSize = readInt("Розмір коміра (см): ", 1, 100);

            Shirts shirts = new Shirts(
                    name, size, price, color, brand, material,
                    quantity, available, sleeveLength, collarSize
            );

            clothesList.add(shirts);

            System.out.println("Об'єкт Shirts успішно створено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Виводить усі об'єкти зі спільного списку.
     * Демонструє поліморфізм через посилання типу Clothes.
     */
    private void displayAllClothes() {
        if (clothesList.isEmpty()) {
            System.out.println("Список одягу порожній.");
            return;
        }

        System.out.println("\n========== СПИСОК ОДЯГУ ==========");

        for (int i = 0; i < clothesList.size(); i++) {
            Clothes clothes = clothesList.get(i);

            System.out.println("\nОб'єкт №" + (i + 1));
            System.out.println(clothes);
            System.out.println("Клас об'єкта: "
                    + clothes.getClass().getSimpleName());
        }

        System.out.println("\nЗагальна кількість об'єктів: "
                + clothesList.size());
    }

    /**
     * Зчитує непорожній текст.
     *
     * @param prompt повідомлення користувачу
     * @return введений текст
     */
    private String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Поле не може бути порожнім.");
        }
    }

    /**
     * Зчитує додатне число.
     *
     * @param prompt повідомлення користувачу
     * @return введене число
     */
    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                double value = Double.parseDouble(
                        scanner.nextLine().replace(',', '.')
                );

                if (Double.isFinite(value) && value > 0) {
                    return value;
                }

                System.out.println("Число повинно бути додатним.");
            } catch (NumberFormatException e) {
                System.out.println("Введіть коректне число.");
            }
        }
    }

    /**
     * Зчитує ціле число в заданому діапазоні.
     *
     * @param prompt повідомлення користувачу
     * @param min мінімальне значення
     * @param max максимальне значення
     * @return введене число
     */
    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);

            try {
                int value = Integer.parseInt(scanner.nextLine());

                if (value >= min && value <= max) {
                    return value;
                }

                System.out.println(
                        "Введіть число від " + min + " до " + max + "."
                );
            } catch (NumberFormatException e) {
                System.out.println("Введіть ціле число.");
            }
        }
    }

    /**
     * Зчитує відповідь про наявність товару.
     *
     * @param prompt повідомлення користувачу
     * @return true або false
     */
    private boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = scanner.nextLine().trim().toLowerCase();

            if (answer.equals("так") || answer.equals("т")
                    || answer.equals("yes") || answer.equals("y")) {
                return true;
            }

            if (answer.equals("ні") || answer.equals("н")
                    || answer.equals("no") || answer.equals("n")) {
                return false;
            }

            System.out.println("Введіть так або ні.");
        }
    }
}


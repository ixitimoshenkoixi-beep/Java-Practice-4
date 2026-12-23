
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Головний клас програми для роботи з ієрархією одягу.
 * Демонструє наслідування, поліморфізм, колекції та пошук об'єктів.
 */
public class Main {

    private final Scanner scanner = new Scanner(System.in);

    /**
     * Єдиний список для зберігання об'єктів усіх типів одягу.
     */
    private final List<Clothes> clothesList = new ArrayList<>();

    public static void main(String[] args) {
        Main application = new Main();
        application.run();
    }

    /**
     * Запускає головне меню програми.
     * Завантажує дані під час запуску та зберігає їх перед завершенням.
     */
    public void run() {
        try {
            FileManager.loadFromFile(clothesList);
        } catch (java.io.IOException exception) {
            System.out.println("Помилка читання файлу: "
                    + exception.getMessage());
        }

        boolean running = true;

        System.out.println("ПРАКТИЧНА РОБОТА №10");
        System.out.println("Пошук у колекціях");

        while (running) {
            System.out.println("\n========== ГОЛОВНЕ МЕНЮ ==========");
            System.out.println("1. Пошук об'єкта");
            System.out.println("2. Створити новий об'єкт");
            System.out.println("3. Вивести інформацію про всі об'єкти");
            System.out.println("4. Завершити роботу");
            System.out.println("==================================");

            int choice = readInt("Ваш вибір: ", 1, 4);

            switch (choice) {
                case 1:
                    searchMenu();
                    break;
                case 2:
                    createObjectMenu();
                    break;
                case 3:
                    displayAllClothes();
                    break;
                case 4:
                    running = false;
                    try {
                        FileManager.saveToFile(clothesList);
                        System.out.println("Дані успішно збережено.");
                    } catch (java.io.IOException exception) {
                        System.out.println("Помилка збереження файлу: "
                                + exception.getMessage());
                    }
                    System.out.println("Роботу програми завершено.");
                    break;
                default:
                    System.out.println("Невідомий пункт меню.");
            }
        }

        scanner.close();
    }

    /**
     * Меню пошуку об'єктів за різними критеріями.
     */
    private void searchMenu() {
        boolean searching = true;

        while (searching) {
            System.out.println("\n========== МЕНЮ ПОШУКУ ==========");
            System.out.println("1. Пошук за назвою");
            System.out.println("2. Пошук за типом");
            System.out.println("3. Пошук за розміром");
            System.out.println("4. Пошук за діапазоном ціни");
            System.out.println("0. Повернутися до головного меню");
            System.out.println("=================================");

            int choice = readInt("Ваш вибір: ", 0, 4);

            switch (choice) {
                case 1:
                    searchByName();
                    break;
                case 2:
                    searchByType();
                    break;
                case 3:
                    searchBySize();
                    break;
                case 4:
                    searchByPriceRange();
                    break;
                case 0:
                    searching = false;
                    System.out.println("Повернення до головного меню.");
                    break;
                default:
                    System.out.println("Невідомий пункт меню.");
            }
        }
    }

    /**
     * Виконує пошук об'єктів за назвою.
     */
    private void searchByName() {
        String name = readText("Введіть назву для пошуку: ");

        List<Clothes> results = findByName(name);

        System.out.println("\nРезультати пошуку за назвою \"" + name + "\":");
        displaySearchResults(results);
    }

    /**
     * Повертає всі об'єкти, назва яких збігається із заданою.
     *
     * @param name назва для пошуку
     * @return список знайдених об'єктів
     */
    private List<Clothes> findByName(String name) {
        List<Clothes> results = new ArrayList<>();

        for (Clothes clothes : clothesList) {
            if (clothes.getName().equalsIgnoreCase(name)) {
                results.add(clothes);
            }
        }

        return results;
    }

    /**
     * Виконує пошук об'єктів за типом.
     */
    private void searchByType() {
        String type = readText("Введіть тип одягу для пошуку: ");

        List<Clothes> results = findByType(type);

        System.out.println("\nРезультати пошуку за типом \"" + type + "\":");
        displaySearchResults(results);
    }

    /**
     * Повертає всі об'єкти із заданим типом.
     *
     * @param type тип одягу для пошуку
     * @return список знайдених об'єктів
     */
    private List<Clothes> findByType(String type) {
        List<Clothes> results = new ArrayList<>();

        for (Clothes clothes : clothesList) {
            if (clothes.getType().equalsIgnoreCase(type)) {
                results.add(clothes);
            }
        }

        return results;
    }

    /**
     * Виконує пошук об'єктів за розміром.
     */
    private void searchBySize() {
        String size = readText("Введіть розмір для пошуку: ");

        List<Clothes> results = findBySize(size);

        System.out.println("\nРезультати пошуку за розміром \"" + size + "\":");
        displaySearchResults(results);
    }

    /**
     * Повертає всі об'єкти із заданим розміром.
     *
     * @param size розмір для пошуку
     * @return список знайдених об'єктів
     */
    private List<Clothes> findBySize(String size) {
        List<Clothes> results = new ArrayList<>();

        for (Clothes clothes : clothesList) {
            if (clothes.getSize().equalsIgnoreCase(size)) {
                results.add(clothes);
            }
        }

        return results;
    }

    /**
     * Виконує пошук об'єктів у заданому діапазоні цін.
     */
    private void searchByPriceRange() {
        double minPrice = readDouble("Введіть мінімальну ціну: ");
        double maxPrice = readDouble("Введіть максимальну ціну: ");

        if (minPrice > maxPrice) {
            System.out.println(
                    "Помилка: мінімальна ціна не може перевищувати максимальну."
            );
            return;
        }

        List<Clothes> results = findByPriceRange(minPrice, maxPrice);

        System.out.println("\nРезультати пошуку за ціною від "
                + minPrice + " до " + maxPrice + " грн:");

        displaySearchResults(results);
    }

    /**
     * Повертає всі об'єкти, ціна яких входить у заданий діапазон.
     *
     * @param minPrice мінімальна ціна
     * @param maxPrice максимальна ціна
     * @return список знайдених об'єктів
     */
    private List<Clothes> findByPriceRange(
            double minPrice, double maxPrice) {

        List<Clothes> results = new ArrayList<>();

        for (Clothes clothes : clothesList) {
            if (clothes.getPrice() >= minPrice
                    && clothes.getPrice() <= maxPrice) {
                results.add(clothes);
            }
        }

        return results;
    }

    /**
     * Виводить результати пошуку.
     *
     * @param results список знайдених об'єктів
     */
    private void displaySearchResults(List<Clothes> results) {
        if (results.isEmpty()) {
            System.out.println(
                    "За заданими критеріями об'єктів не знайдено."
            );
            return;
        }

        for (int i = 0; i < results.size(); i++) {
            Clothes clothes = results.get(i);

            System.out.println("\nЗнайдений об'єкт №" + (i + 1));
            System.out.println(clothes);
            System.out.println("Клас об'єкта: "
                    + clothes.getClass().getSimpleName());
        }

        System.out.println("\nКількість знайдених об'єктів: "
                + results.size());
    }

    /**
     * Меню вибору типу нового об'єкта.
     */
    private void createObjectMenu() {
        System.out.println("\n========== СТВОРЕННЯ ОБ'ЄКТА ==========");
        System.out.println("1. Звичайний одяг (Clothes)");
        System.out.println("2. Штани (Pants)");
        System.out.println("3. Сорочка (Shirts)");
        System.out.println("4. Куртка (Jacket)");
        System.out.println("5. Сукня (Dress)");
        System.out.println("0. Повернутися до головного меню");
        System.out.println("======================================");

        int choice = readInt("Оберіть тип об'єкта: ", 0, 5);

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
                createJacket();
                break;
            case 5:
                createDress();
                break;
            case 0:
                System.out.println("Повернення до головного меню.");
                break;
            default:
                System.out.println("Невідомий тип об'єкта.");
        }
    }

    /**
     * Зчитує спільні характеристики одягу.
     */
    private String[] readCommonTextFields() {
        String name = readText("Назва: ");
        String size = readText("Розмір: ");
        String color = readText("Колір: ");
        String brand = readText("Бренд: ");
        String material = readText("Матеріал: ");

        return new String[]{name, size, color, brand, material};
    }

    /**
     * Створює звичайний об'єкт Clothes.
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
     * Створює об'єкт класу Pants.
     */
    private void createPants() {
        try {
            System.out.println("\nСтворення штанів:");

            String[] fields = readCommonTextFields();
            double price = readDouble("Ціна: ");
            int quantity = readInt("Кількість: ", 0, Integer.MAX_VALUE);
            boolean available = readYesNo("Є в наявності? (так/ні): ");
            int waistSize = readInt("Обхват талії (см): ", 1, 300);
            int length = readInt("Довжина (см): ", 1, 300);

            Pants pants = new Pants(
                    fields[0], fields[1], price, fields[2],
                    fields[3], fields[4], quantity, available,
                    waistSize, length
            );

            clothesList.add(pants);
            System.out.println("Об'єкт Pants успішно створено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює об'єкт класу Shirts.
     */
    private void createShirts() {
        try {
            System.out.println("\nСтворення сорочки:");

            String[] fields = readCommonTextFields();
            double price = readDouble("Ціна: ");
            int quantity = readInt("Кількість: ", 0, Integer.MAX_VALUE);
            boolean available = readYesNo("Є в наявності? (так/ні): ");
            int sleeveLength = readInt("Довжина рукава (см): ", 1, 300);
            int collarSize = readInt("Розмір коміра (см): ", 1, 100);

            Shirts shirts = new Shirts(
                    fields[0], fields[1], price, fields[2],
                    fields[3], fields[4], quantity, available,
                    sleeveLength, collarSize
            );

            clothesList.add(shirts);
            System.out.println("Об'єкт Shirts успішно створено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює об'єкт класу Jacket.
     */
    private void createJacket() {
        try {
            System.out.println("\nСтворення куртки:");

            String[] fields = readCommonTextFields();
            double price = readDouble("Ціна: ");
            int quantity = readInt("Кількість: ", 0, Integer.MAX_VALUE);
            boolean available = readYesNo("Є в наявності? (так/ні): ");
            String season = readText("Сезон: ");
            String insulationType = readText("Тип утеплювача: ");

            Jacket jacket = new Jacket(
                    fields[0], fields[1], price, fields[2],
                    fields[3], fields[4], quantity, available,
                    season, insulationType
            );

            clothesList.add(jacket);
            System.out.println("Об'єкт Jacket успішно створено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Створює об'єкт класу Dress.
     */
    private void createDress() {
        try {
            System.out.println("\nСтворення сукні:");

            String[] fields = readCommonTextFields();
            double price = readDouble("Ціна: ");
            int quantity = readInt("Кількість: ", 0, Integer.MAX_VALUE);
            boolean available = readYesNo("Є в наявності? (так/ні): ");
            int length = readInt("Довжина сукні (см): ", 1, 300);
            String style = readText("Фасон: ");

            Dress dress = new Dress(
                    fields[0], fields[1], price, fields[2],
                    fields[3], fields[4], quantity, available,
                    length, style
            );

            clothesList.add(dress);
            System.out.println("Об'єкт Dress успішно створено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Виводить усі об'єкти зі спільного списку.
     * Демонструє поліморфізм.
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

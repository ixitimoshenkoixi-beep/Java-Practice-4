import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Base64;
import java.util.List;

/**
 * Клас для збереження та відновлення об'єктів одягу з файлу.
 */
public class FileManager {

    private static final String FILE_NAME = "input.txt";

    private FileManager() {
    }

    /**
     * Завантажує об'єкти з файлу до переданого списку.
     *
     * @param clothesList список для завантажених об'єктів
     * @throws IOException якщо виникла помилка читання файлу
     */
    public static void loadFromFile(List<Clothes> clothesList)
            throws IOException {

        Path path = Paths.get(FILE_NAME);

        if (!Files.exists(path)) {
            System.out.println("Файл input.txt не знайдено. "
                    + "Починаємо роботу з порожнім списком.");
            return;
        }

        int loaded = 0;
        int lineNumber = 0;

        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    Clothes clothes = parseLine(line);
                    clothesList.add(clothes);
                    loaded++;
                } catch (RuntimeException exception) {
                    System.out.println("Помилка у рядку "
                            + lineNumber + ": "
                            + exception.getMessage());
                }
            }
        }

        System.out.println("Завантажено об'єктів: " + loaded);
    }

    /**
     * Зберігає всі об'єкти списку у файл.
     *
     * @param clothesList список об'єктів одягу
     * @throws IOException якщо виникла помилка запису
     */
    public static void saveToFile(List<Clothes> clothesList)
            throws IOException {

        Path path = Paths.get(FILE_NAME);

        try (BufferedWriter writer = Files.newBufferedWriter(
                path,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {

            for (Clothes clothes : clothesList) {
                writer.write(formatObject(clothes));
                writer.newLine();
            }
        }

        System.out.println("Збережено об'єктів: "
                + clothesList.size());
    }

    /**
     * Перетворює об'єкт одягу на рядок для файлу.
     */
    private static String formatObject(Clothes clothes) {
        StringBuilder result = new StringBuilder();

        if (clothes instanceof Pants) {
            Pants pants = (Pants) clothes;
            result.append("PANTS");
            appendCommonFields(result, clothes);
            result.append("|").append(pants.getWaistSize());
            result.append("|").append(pants.getLength());

        } else if (clothes instanceof Shirts) {
            Shirts shirts = (Shirts) clothes;
            result.append("SHIRTS");
            appendCommonFields(result, clothes);
            result.append("|").append(shirts.getSleeveLength());
            result.append("|").append(shirts.getCollarSize());

        } else if (clothes instanceof Jacket) {
            Jacket jacket = (Jacket) clothes;
            result.append("JACKET");
            appendCommonFields(result, clothes);
            result.append("|").append(encode(jacket.getSeason()));
            result.append("|").append(encode(jacket.getInsulationType()));

        } else if (clothes instanceof Dress) {
            Dress dress = (Dress) clothes;
            result.append("DRESS");
            appendCommonFields(result, clothes);
            result.append("|").append(dress.getLength());
            result.append("|").append(encode(dress.getStyle()));

        } else {
            result.append("CLOTHES");
            result.append("|").append(encode(clothes.getName()));
            result.append("|").append(encode(clothes.getType()));
            result.append("|").append(encode(clothes.getSize()));
            result.append("|").append(clothes.getPrice());
            result.append("|").append(encode(clothes.getColor()));
            result.append("|").append(encode(clothes.getBrand()));
            result.append("|").append(encode(clothes.getMaterial()));
            result.append("|").append(clothes.getQuantity());
            result.append("|").append(clothes.isAvailable());
        }

        return result.toString();
    }

    /**
     * Додає спільні характеристики дочірнього об'єкта.
     */
    private static void appendCommonFields(
            StringBuilder result, Clothes clothes) {

        result.append("|").append(encode(clothes.getName()));
        result.append("|").append(encode(clothes.getSize()));
        result.append("|").append(clothes.getPrice());
        result.append("|").append(encode(clothes.getColor()));
        result.append("|").append(encode(clothes.getBrand()));
        result.append("|").append(encode(clothes.getMaterial()));
        result.append("|").append(clothes.getQuantity());
        result.append("|").append(clothes.isAvailable());
    }

    /**
     * Відновлює об'єкт з одного рядка файлу.
     */
    private static Clothes parseLine(String line) {
        String[] fields = line.split("\\|", -1);

        String objectType = fields[0];

        if ("CLOTHES".equals(objectType)) {
            checkFieldCount(fields, 10);

            return new Clothes(
                    decode(fields[1]),
                    decode(fields[2]),
                    decode(fields[3]),
                    Double.parseDouble(fields[4]),
                    decode(fields[5]),
                    decode(fields[6]),
                    decode(fields[7]),
                    Integer.parseInt(fields[8]),
                    parseBoolean(fields[9])
            );
        }

        checkFieldCount(fields, 11);

        String name = decode(fields[1]);
        String size = decode(fields[2]);
        double price = Double.parseDouble(fields[3]);
        String color = decode(fields[4]);
        String brand = decode(fields[5]);
        String material = decode(fields[6]);
        int quantity = Integer.parseInt(fields[7]);
        boolean available = parseBoolean(fields[8]);

        switch (objectType) {
            case "PANTS":
                return new Pants(
                        name, size, price, color, brand, material,
                        quantity, available,
                        Integer.parseInt(fields[9]),
                        Integer.parseInt(fields[10])
                );

            case "SHIRTS":
                return new Shirts(
                        name, size, price, color, brand, material,
                        quantity, available,
                        Integer.parseInt(fields[9]),
                        Integer.parseInt(fields[10])
                );

            case "JACKET":
                return new Jacket(
                        name, size, price, color, brand, material,
                        quantity, available,
                        decode(fields[9]),
                        decode(fields[10])
                );

            case "DRESS":
                return new Dress(
                        name, size, price, color, brand, material,
                        quantity, available,
                        Integer.parseInt(fields[9]),
                        decode(fields[10])
                );

            default:
                throw new IllegalArgumentException(
                        "Невідомий тип об'єкта: " + objectType);
        }
    }

    /**
     * Перевіряє кількість полів у записі.
     */
    private static void checkFieldCount(
            String[] fields, int expected) {

        if (fields.length != expected) {
            throw new IllegalArgumentException(
                    "Неправильна кількість полів. Очікується: "
                            + expected + ", отримано: "
                            + fields.length);
        }
    }

    /**
     * Перевіряє та перетворює значення на boolean.
     */
    private static boolean parseBoolean(String value) {
        if (!"true".equals(value) && !"false".equals(value)) {
            throw new IllegalArgumentException(
                    "Некоректне логічне значення: " + value);
        }

        return Boolean.parseBoolean(value);
    }

    /**
     * Кодує текст у Base64.
     */
    private static String encode(String value) {
        return Base64.getEncoder().encodeToString(
                value.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Декодує текст із Base64.
     */
    private static String decode(String value) {
        byte[] bytes = Base64.getDecoder().decode(value);
        return new String(bytes, StandardCharsets.UTF_8);
    }
}

import java.util.Scanner;

/**
 * Головний клас програми для роботи з масивом об'єктів Clothes.
 */
public class Main {

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int count;

        System.out.print("Введіть кількість предметів одягу: ");

        while (!scanner.hasNextInt()) {
            System.out.println("Помилка! Введіть ціле число.");
            scanner.next();
            System.out.print("Введіть кількість предметів одягу: ");
        }

        count = scanner.nextInt();
        scanner.nextLine();

        if (count <= 0) {
            System.out.println("Кількість предметів повинна бути більшою за нуль.");
            scanner.close();
            return;
        }

        Clothes[] clothesArray = new Clothes[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nПредмет одягу №" + (i + 1));

            System.out.print("Назва: ");
            String name = scanner.nextLine();

            System.out.print("Тип: ");
            String type = scanner.nextLine();

            System.out.print("Розмір: ");
            String size = scanner.nextLine();

            double price;

            System.out.print("Ціна: ");

            while (!scanner.hasNextDouble()) {
                System.out.println("Помилка! Введіть числову ціну.");
                scanner.next();
                System.out.print("Ціна: ");
            }

            price = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Колір: ");
            String color = scanner.nextLine();

            clothesArray[i] = new Clothes(
                    name, type, size, price, color
            );
        }

        System.out.println("\n========== СПИСОК ОДЯГУ ==========");

        for (int i = 0; i < clothesArray.length; i++) {
            System.out.println(
                    (i + 1) + ". " + clothesArray[i].toString()
            );
        }

        scanner.close();
    }
}

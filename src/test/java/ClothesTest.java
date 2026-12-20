import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тести базового та дочірніх класів одягу.
 * Перевіряють наслідування і поліморфізм.
 */
public class ClothesTest {

    /**
     * Створює тестовий базовий об'єкт Clothes.
     */
    private Clothes createClothes() {
        return new Clothes(
                "Футболка", "Повсякденний", "M",
                500.0, "Чорний", "Nike",
                "Бавовна", 10, true
        );
    }

    /**
     * Перевіряє створення об'єкта базового класу.
     */
    @Test
    void shouldCreateClothes() {
        Clothes clothes = createClothes();

        assertEquals("Футболка", clothes.getName());
        assertEquals("Повсякденний", clothes.getType());
        assertEquals(500.0, clothes.getPrice());
    }

    /**
     * Перевіряє створення об'єкта дочірнього класу Pants.
     */
    @Test
    void shouldCreatePants() {
        Pants pants = new Pants(
                "Джинси", "L", 1200.0,
                "Синій", "Levi's", "Джинс",
                5, true, 90, 105
        );

        assertEquals("Джинси", pants.getName());
        assertEquals("Штани", pants.getType());
        assertEquals(90, pants.getWaistSize());
        assertEquals(105, pants.getLength());
    }

    /**
     * Перевіряє створення об'єкта дочірнього класу Shirts.
     */
    @Test
    void shouldCreateShirts() {
        Shirts shirts = new Shirts(
                "Сорочка", "M", 800.0,
                "Біла", "Zara", "Бавовна",
                7, true, 65, 40
        );

        assertEquals("Сорочка", shirts.getName());
        assertEquals("Сорочка", shirts.getType());
        assertEquals(65, shirts.getSleeveLength());
        assertEquals(40, shirts.getCollarSize());
    }

    /**
     * Перевіряє наслідування класу Pants від Clothes.
     */
    @Test
    void pantsShouldInheritFromClothes() {
        Pants pants = new Pants(
                "Штани", "L", 1000.0,
                "Чорний", "Adidas", "Бавовна",
                3, true, 85, 100
        );

        assertInstanceOf(Clothes.class, pants);
    }

    /**
     * Перевіряє наслідування класу Shirts від Clothes.
     */
    @Test
    void shirtsShouldInheritFromClothes() {
        Shirts shirts = new Shirts(
                "Сорочка", "M", 700.0,
                "Блакитний", "Nike", "Бавовна",
                4, true, 60, 39
        );

        assertInstanceOf(Clothes.class, shirts);
    }

    /**
     * Перевіряє поліморфне зберігання різних об'єктів
     * в одному списку типу Clothes.
     */
    @Test
    void shouldStoreDifferentTypesInOneList() {
        List<Clothes> clothesList = new ArrayList<>();

        clothesList.add(createClothes());

        clothesList.add(new Pants(
                "Джинси", "L", 1200.0,
                "Синій", "Levi's", "Джинс",
                5, true, 90, 105
        ));

        clothesList.add(new Shirts(
                "Сорочка", "M", 800.0,
                "Біла", "Zara", "Бавовна",
                7, true, 65, 40
        ));

        assertEquals(3, clothesList.size());
        assertInstanceOf(Clothes.class, clothesList.get(0));
        assertInstanceOf(Pants.class, clothesList.get(1));
        assertInstanceOf(Shirts.class, clothesList.get(2));
    }

    /**
     * Перевіряє перевизначення toString() у дочірніх класах.
     */
    @Test
    void shouldUsePolymorphicToString() {
        List<Clothes> clothesList = new ArrayList<>();

        clothesList.add(new Pants(
                "Джинси", "L", 1200.0,
                "Синій", "Levi's", "Джинс",
                5, true, 90, 105
        ));

        clothesList.add(new Shirts(
                "Сорочка", "M", 800.0,
                "Біла", "Zara", "Бавовна",
                7, true, 65, 40
        ));

        assertTrue(clothesList.get(0).toString().contains("обхват талії"));
        assertTrue(clothesList.get(1).toString().contains("довжина рукава"));
    }

    /**
     * Перевіряє відхилення некоректної ціни.
     */
    @Test
    void shouldRejectInvalidPrice() {
        assertThrows(IllegalArgumentException.class, () ->
                new Clothes(
                        "Футболка", "Повсякденний", "M",
                        -100.0, "Чорний", "Nike",
                        "Бавовна", 10, true
                )
        );
    }

    /**
     * Перевіряє відхилення некоректного обхвату талії.
     */
    @Test
    void shouldRejectInvalidWaistSize() {
        assertThrows(IllegalArgumentException.class, () ->
                new Pants(
                        "Штани", "L", 1000.0,
                        "Чорний", "Adidas", "Бавовна",
                        3, true, 0, 100
                )
        );
    }

    /**
     * Перевіряє відхилення некоректної довжини рукава.
     */
    @Test
    void shouldRejectInvalidSleeveLength() {
        assertThrows(IllegalArgumentException.class, () ->
                new Shirts(
                        "Сорочка", "M", 700.0,
                        "Блакитний", "Nike", "Бавовна",
                        4, true, 0, 39
                )
        );
    }
}

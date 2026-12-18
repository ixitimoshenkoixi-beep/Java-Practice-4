import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Автоматичні тести для класів Clothes,
 * ClothingStore та ClothingCategory.
 */
public class ClothesTest {

    /**
     * Створює тестовий об'єкт одягу.
     *
     * @return тестовий об'єкт Clothes
     */
    private Clothes createTestClothes() {
        return new Clothes(
                "Футболка",
                "Повсякденний",
                "M",
                500,
                "Чорний",
                "Nike",
                "Бавовна",
                10,
                true
        );
    }

    /**
     * Перевіряє виняток при встановленні від'ємної ціни.
     */
    @Test
    void shouldThrowExceptionWhenInvalidPriceInSetter() {
        Clothes clothes = createTestClothes();

        assertThrows(IllegalArgumentException.class, () -> {
            clothes.setPrice(-100);
        });
    }

    /**
     * Перевіряє виняток при створенні об'єкта
     * з порожньою назвою.
     */
    @Test
    void shouldThrowExceptionWhenInvalidNameInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Clothes(
                    "",
                    "Повсякденний",
                    "M",
                    500,
                    "Чорний",
                    "Nike",
                    "Бавовна",
                    10,
                    true
            );
        });
    }

    /**
     * Перевіряє виняток при встановленні нульової ціни.
     */
    @Test
    void shouldThrowExceptionWhenZeroPriceInSetter() {
        Clothes clothes = createTestClothes();

        assertThrows(IllegalArgumentException.class, () -> {
            clothes.setPrice(0);
        });
    }

    /**
     * Перевіряє виняток при встановленні від'ємної кількості.
     */
    @Test
    void shouldThrowExceptionWhenNegativeQuantityInSetter() {
        Clothes clothes = createTestClothes();

        assertThrows(IllegalArgumentException.class, () -> {
            clothes.setQuantity(-5);
        });
    }

    /**
     * Перевіряє правильність роботи конструктора копіювання.
     */
    @Test
    void shouldCreateCopyOfClothes() {
        Clothes original = createTestClothes();
        Clothes copy = new Clothes(original);

        assertNotSame(original, copy);
        assertEquals(original.toString(), copy.toString());
    }

    /**
     * Перевіряє збільшення статичного лічильника
     * після створення нового об'єкта.
     */
    @Test
    void shouldIncreaseObjectCount() {
        int previousCount = Clothes.getObjectCount();

        createTestClothes();

        assertEquals(previousCount + 1, Clothes.getObjectCount());
    }

    /**
     * Перевіряє додавання товару до магазину
     * та підрахунок загальної кількості товарів.
     */
    @Test
    void shouldAddClothesToStore() {
        ClothingStore store = new ClothingStore();
        Clothes clothes = createTestClothes();

        store.addClothes(ClothingCategory.TOPWEAR, clothes);

        assertEquals(1, store.getClothesCount());
        assertEquals(
                1,
                store.getClothesByCategory(ClothingCategory.TOPWEAR).size()
        );
    }

    /**
     * Перевіряє, що магазин зберігає доданий об'єкт.
     */
    @Test
    void shouldReturnAddedClothesFromStore() {
        ClothingStore store = new ClothingStore();
        Clothes clothes = createTestClothes();

        store.addClothes(ClothingCategory.TOPWEAR, clothes);

        assertSame(
                clothes,
                store.getClothesByCategory(ClothingCategory.TOPWEAR).get(0)
        );
    }

    /**
     * Перевіряє відхилення некоректної категорії.
     */
    @Test
    void shouldThrowExceptionWhenCategoryIsNull() {
        ClothingStore store = new ClothingStore();
        Clothes clothes = createTestClothes();

        assertThrows(IllegalArgumentException.class, () -> {
            store.addClothes(null, clothes);
        });
    }

    /**
     * Перевіряє наявність категорій та їхніх описів.
     */
    @Test
    void shouldHaveClothingCategories() {
        assertEquals(5, ClothingCategory.values().length);
        assertEquals(
                "Футболки та сорочки",
                ClothingCategory.TOPWEAR.getDescription()
        );
    }
}
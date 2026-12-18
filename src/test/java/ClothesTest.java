import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Автоматичні тести для класу Clothes.
 */
public class ClothesTest {

    /**
     * Перевіряє виняток при встановленні від'ємної ціни.
     */
    @Test
    void shouldThrowExceptionWhenInvalidPriceInSetter() {
        Clothes clothes = new Clothes(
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
        Clothes clothes = new Clothes(
                "Футболка", "Повсякденний", "M",
                500, "Чорний", "Nike",
                "Бавовна", 10, true
        );

        assertThrows(IllegalArgumentException.class, () -> {
            clothes.setPrice(0);
        });
    }

    /**
     * Перевіряє виняток при встановленні від'ємної кількості.
     */
    @Test
    void shouldThrowExceptionWhenNegativeQuantityInSetter() {
        Clothes clothes = new Clothes(
                "Футболка", "Повсякденний", "M",
                500, "Чорний", "Nike",
                "Бавовна", 10, true
        );

        assertThrows(IllegalArgumentException.class, () -> {
            clothes.setQuantity(-5);
        });
    }
}

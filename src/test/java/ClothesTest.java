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

    @Test
    void shouldCreateClothes() {
        Clothes clothes = createClothes();

        assertEquals("Футболка", clothes.getName());
        assertEquals("Повсякденний", clothes.getType());
        assertEquals(500.0, clothes.getPrice());
    }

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

    @Test
    void pantsShouldInheritFromClothes() {
        Pants pants = new Pants(
                "Штани", "L", 1000.0,
                "Чорний", "Adidas", "Бавовна",
                3, true, 85, 100
        );

        assertInstanceOf(Clothes.class, pants);
    }

    @Test
    void shirtsShouldInheritFromClothes() {
        Shirts shirts = new Shirts(
                "Сорочка", "M", 700.0,
                "Блакитний", "Nike", "Бавовна",
                4, true, 60, 39
        );

        assertInstanceOf(Clothes.class, shirts);
    }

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

    /**
     * Перевіряє створення об'єкта Jacket.
     */
    @Test
    void shouldCreateJacket() {
        Jacket jacket = new Jacket(
                "Зимова куртка", "XL", 2500.0,
                "Чорний", "Adidas", "Поліестер",
                3, true, "Зима", "Синтепон"
        );

        assertEquals("Зимова куртка", jacket.getName());
        assertEquals("Куртка", jacket.getType());
        assertEquals("Зима", jacket.getSeason());
        assertEquals("Синтепон", jacket.getInsulationType());
    }

    /**
     * Перевіряє створення об'єкта Dress.
     */
    @Test
    void shouldCreateDress() {
        Dress dress = new Dress(
                "Літня сукня", "M", 1500.0,
                "Червоний", "Mango", "Бавовна",
                4, true, 100, "Класичний"
        );

        assertEquals("Літня сукня", dress.getName());
        assertEquals("Сукня", dress.getType());
        assertEquals(100, dress.getLength());
        assertEquals("Класичний", dress.getStyle());
    }

    /**
     * Перевіряє наслідування класу Jacket.
     */
    @Test
    void jacketShouldInheritFromClothes() {
        Jacket jacket = new Jacket(
                "Куртка", "L", 2000.0,
                "Синій", "Nike", "Поліестер",
                2, true, "Осінь", "Пух"
        );

        assertInstanceOf(Clothes.class, jacket);
    }

    /**
     * Перевіряє наслідування класу Dress.
     */
    @Test
    void dressShouldInheritFromClothes() {
        Dress dress = new Dress(
                "Сукня", "M", 1200.0,
                "Червоний", "Mango", "Бавовна",
                3, true, 90, "Вечірній"
        );

        assertInstanceOf(Clothes.class, dress);
    }

    /**
     * Перевіряє зберігання всіх п'яти типів
     * в одній колекції Clothes.
     */
    @Test
    void shouldStoreAllFiveTypesInOneList() {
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
        clothesList.add(new Jacket(
                "Куртка", "XL", 2500.0,
                "Чорний", "Adidas", "Поліестер",
                3, true, "Зима", "Синтепон"
        ));
        clothesList.add(new Dress(
                "Сукня", "M", 1500.0,
                "Червоний", "Mango", "Бавовна",
                4, true, 100, "Класичний"
        ));

        assertEquals(5, clothesList.size());
        assertInstanceOf(Clothes.class, clothesList.get(0));
        assertInstanceOf(Pants.class, clothesList.get(1));
        assertInstanceOf(Shirts.class, clothesList.get(2));
        assertInstanceOf(Jacket.class, clothesList.get(3));
        assertInstanceOf(Dress.class, clothesList.get(4));
    }

    /**
     * Перевіряє відхилення некоректної довжини сукні.
     */
    @Test
    void shouldRejectInvalidDressLength() {
        assertThrows(IllegalArgumentException.class, () ->
                new Dress(
                        "Сукня", "M", 1500.0,
                        "Червоний", "Mango", "Бавовна",
                        4, true, 0, "Класичний"
                )
        );
    }

    /**
     * Перевіряє відхилення порожнього сезону куртки.
     */
    @Test
    void shouldRejectEmptyJacketSeason() {
        assertThrows(IllegalArgumentException.class, () ->
                new Jacket(
                        "Куртка", "L", 2000.0,
                        "Чорний", "Nike", "Поліестер",
                        2, true, "", "Синтепон"
                )
        );
    }
}

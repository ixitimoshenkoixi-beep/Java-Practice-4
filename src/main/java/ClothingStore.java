import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Клас магазину одягу.
 * Агрегує товари за категоріями.
 */
public class ClothingStore {

    private final Map<ClothingCategory, List<Clothes>> clothesByCategory;

    /**
     * Створює порожній магазин.
     */
    public ClothingStore() {
        clothesByCategory = new EnumMap<>(ClothingCategory.class);

        for (ClothingCategory category : ClothingCategory.values()) {
            clothesByCategory.put(category, new ArrayList<>());
        }
    }

    /**
     * Додає товар до відповідної категорії.
     *
     * @param category категорія товару
     * @param clothes товар
     * @throws IllegalArgumentException якщо аргументи некоректні
     */
    public void addClothes(ClothingCategory category, Clothes clothes) {
        if (category == null || clothes == null) {
            throw new IllegalArgumentException(
                    "Категорія та товар не можуть бути null."
            );
        }

        clothesByCategory.get(category).add(clothes);
    }

    /**
     * Повертає товари вибраної категорії.
     *
     * @param category категорія товару
     * @return копія списку товарів
     */
    public List<Clothes> getClothesByCategory(ClothingCategory category) {
        if (category == null) {
            throw new IllegalArgumentException(
                    "Категорія не може бути null."
            );
        }

        return new ArrayList<>(clothesByCategory.get(category));
    }

    /**
     * Повертає загальну кількість товарів.
     *
     * @return кількість товарів у магазині
     */
    public int getClothesCount() {
        int count = 0;

        for (List<Clothes> clothes : clothesByCategory.values()) {
            count += clothes.size();
        }

        return count;
    }
}
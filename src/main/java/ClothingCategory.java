/**
 * Перерахування категорій одягу.
 * Містить фіксований набір можливих категорій.
 */
public enum ClothingCategory {

    /** Верхній одяг. */
    OUTERWEAR("Верхній одяг"),

    /** Футболки та сорочки. */
    TOPWEAR("Футболки та сорочки"),

    /** Штани та джинси. */
    TROUSERS("Штани та джинси"),

    /** Взуття. */
    FOOTWEAR("Взуття"),

    /** Аксесуари. */
    ACCESSORIES("Аксесуари");

    private final String description;

    /**
     * Створює категорію з її назвою.
     *
     * @param description назва категорії
     */
    ClothingCategory(String description) {
        this.description = description;
    }

    /**
     * Повертає назву категорії.
     *
     * @return назва категорії
     */
    public String getDescription() {
        return description;
    }
}

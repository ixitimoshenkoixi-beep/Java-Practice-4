import java.util.Objects;

/**
 * Клас для представлення предмета одягу.
 * Містить інформацію про назву, тип, розмір, ціну,
 * колір, бренд, матеріал, кількість та наявність.
 */
public class Clothes {

    /**
     * Лічильник успішно створених об'єктів класу Clothes.
     */
    private static int objectCount = 0;

    private String name;
    private String type;
    private String size;
    private double price;
    private String color;
    private String brand;
    private String material;
    private int quantity;
    private boolean available;

    /**
     * Створює об'єкт одягу з перевіркою параметрів.
     *
     * @param name назва одягу
     * @param type тип одягу
     * @param size розмір
     * @param price ціна
     * @param color колір
     * @param brand бренд
     * @param material матеріал
     * @param quantity кількість
     * @param available наявність товару
     * @throws IllegalArgumentException якщо дані некоректні
     */
    public Clothes(String name, String type, String size,
                   double price, String color, String brand,
                   String material, int quantity, boolean available) {

        setName(name);
        setType(type);
        setSize(size);
        setPrice(price);
        setColor(color);
        setBrand(brand);
        setMaterial(material);
        setQuantity(quantity);
        setAvailable(available);

        objectCount++;
    }

    /**
     * Перевіряє об'єкт перед копіюванням.
     *
     * @param other об'єкт для копіювання
     * @return перевірений об'єкт
     * @throws IllegalArgumentException якщо передано null
     */
    private static Clothes requireOther(Clothes other) {
        if (other == null) {
            throw new IllegalArgumentException(
                    "Об'єкт для копіювання не може бути null."
            );
        }
        return other;
    }

    /**
     * Створює копію переданого об'єкта одягу.
     *
     * @param other об'єкт для копіювання
     * @throws IllegalArgumentException якщо передано null
     */
    public Clothes(Clothes other) {
        this(
                requireOther(other).getName(),
                other.getType(),
                other.getSize(),
                other.getPrice(),
                other.getColor(),
                other.getBrand(),
                other.getMaterial(),
                other.getQuantity(),
                other.isAvailable()
        );
    }

    /**
     * Повертає кількість успішно створених об'єктів Clothes.
     *
     * @return загальна кількість створених об'єктів
     */
    public static int getObjectCount() {
        return objectCount;
    }

    /**
     * Перевіряє коректність текстового значення.
     *
     * @param value текстове значення
     * @param field назва поля
     * @throws IllegalArgumentException якщо рядок порожній або null
     */
    private void validateText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    field + " не може бути порожнім."
            );
        }
    }

    /**
     * Повертає назву предмета одягу.
     *
     * @return назва одягу
     */
    public String getName() {
        return name;
    }

    /**
     * Встановлює назву одягу.
     *
     * @param name назва
     */
    public void setName(String name) {
        validateText(name, "Назва");
        this.name = name.trim();
    }

    /**
     * Повертає тип предмета одягу.
     *
     * @return тип одягу
     */
    public String getType() {
        return type;
    }

    /**
     * Встановлює тип одягу.
     *
     * @param type тип
     */
    public void setType(String type) {
        validateText(type, "Тип");
        this.type = type.trim();
    }

    /**
     * Повертає розмір предмета одягу.
     *
     * @return розмір одягу
     */
    public String getSize() {
        return size;
    }

    /**
     * Встановлює розмір одягу.
     *
     * @param size розмір
     */
    public void setSize(String size) {
        validateText(size, "Розмір");
        this.size = size.trim();
    }

    /**
     * Повертає ціну предмета одягу.
     *
     * @return ціна одягу
     */
    public double getPrice() {
        return price;
    }

    /**
     * Встановлює ціну одягу.
     *
     * @param price ціна
     * @throws IllegalArgumentException якщо ціна не додатна
     */
    public void setPrice(double price) {
        if (!Double.isFinite(price) || price <= 0) {
            throw new IllegalArgumentException(
                    "Ціна повинна бути додатним числом."
            );
        }
        this.price = price;
    }

    /**
     * Повертає колір предмета одягу.
     *
     * @return колір одягу
     */
    public String getColor() {
        return color;
    }

    /**
     * Встановлює колір одягу.
     *
     * @param color колір
     */
    public void setColor(String color) {
        validateText(color, "Колір");
        this.color = color.trim();
    }

    /**
     * Повертає бренд предмета одягу.
     *
     * @return бренд одягу
     */
    public String getBrand() {
        return brand;
    }

    /**
     * Встановлює бренд одягу.
     *
     * @param brand бренд
     */
    public void setBrand(String brand) {
        validateText(brand, "Бренд");
        this.brand = brand.trim();
    }

    /**
     * Повертає матеріал предмета одягу.
     *
     * @return матеріал одягу
     */
    public String getMaterial() {
        return material;
    }

    /**
     * Встановлює матеріал одягу.
     *
     * @param material матеріал
     */
    public void setMaterial(String material) {
        validateText(material, "Матеріал");
        this.material = material.trim();
    }

    /**
     * Повертає кількість одиниць одягу.
     *
     * @return кількість одиниць
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Встановлює кількість одиниць одягу.
     *
     * @param quantity кількість
     * @throws IllegalArgumentException якщо кількість від'ємна
     */
    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException(
                    "Кількість не може бути від'ємною."
            );
        }
        this.quantity = quantity;
    }

    /**
     * Перевіряє наявність предмета одягу.
     *
     * @return true, якщо товар є в наявності
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Встановлює стан наявності товару.
     *
     * @param available наявність товару
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Повертає текстове представлення об'єкта.
     *
     * @return інформація про одяг
     */
    @Override
    public String toString() {
        return "Назва: " + name
                + ", тип: " + type
                + ", розмір: " + size
                + ", ціна: " + price + " грн"
                + ", колір: " + color
                + ", бренд: " + brand
                + ", матеріал: " + material
                + ", кількість: " + quantity
                + ", наявність: " + (available ? "так" : "ні");
    }

    /**
     * Перевіряє рівність двох об'єктів одягу.
     *
     * @param obj об'єкт для порівняння
     * @return true, якщо об'єкти однакові
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Clothes clothes = (Clothes) obj;

        return Double.compare(price, clothes.price) == 0
                && quantity == clothes.quantity
                && available == clothes.available
                && Objects.equals(name, clothes.name)
                && Objects.equals(type, clothes.type)
                && Objects.equals(size, clothes.size)
                && Objects.equals(color, clothes.color)
                && Objects.equals(brand, clothes.brand)
                && Objects.equals(material, clothes.material);
    }

    /**
     * Повертає хеш-код об'єкта одягу.
     *
     * @return хеш-код об'єкта
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, type, size, price, color,
                brand, material, quantity, available);
    }
}

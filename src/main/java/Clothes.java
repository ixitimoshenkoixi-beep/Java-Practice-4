import java.util.Objects;

/**
 * Базовий клас для представлення предмета одягу.
 * Містить загальні характеристики одягу.
 */
public class Clothes {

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
     * Повертає назву одягу.
     *
     * @return назва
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
     * Повертає тип одягу.
     *
     * @return тип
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
     * Повертає розмір одягу.
     *
     * @return розмір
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
     * Повертає ціну одягу.
     *
     * @return ціна
     */
    public double getPrice() {
        return price;
    }

    /**
     * Встановлює ціну одягу.
     *
     * @param price ціна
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
     * Повертає колір одягу.
     *
     * @return колір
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
     * Повертає бренд одягу.
     *
     * @return бренд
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
     * Повертає матеріал одягу.
     *
     * @return матеріал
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
     * @return кількість
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Встановлює кількість одиниць одягу.
     *
     * @param quantity кількість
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
     * Перевіряє наявність одягу.
     *
     * @return true, якщо товар є в наявності
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Встановлює наявність одягу.
     *
     * @param available наявність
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
     * Повертає хеш-код об'єкта.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, type, size, price, color,
                brand, material, quantity, available);
    }
}

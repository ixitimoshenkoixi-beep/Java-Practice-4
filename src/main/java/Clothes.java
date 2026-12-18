import java.util.Objects;

/**
 * Клас для представлення предмета одягу.
 * Містить інформацію про назву, тип, розмір, ціну,
 * колір, бренд, матеріал, кількість та наявність.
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
     * Створює об'єкт одягу.
     *
     * @param name назва одягу
     * @param type тип одягу
     * @param size розмір
     * @param price ціна
     * @param color колір
     */
    public Clothes(String name, String type, String size,
                   double price, String color, String brand,
                   String material, int quantity, boolean available) {
        this.name = name;
        this.type = type;
        this.size = size;
        this.price = price;
        this.color = color;
        this.brand = brand;
        this.material = material;
        this.quantity = quantity;
        this.available = available;
    }

    /** @return назва одягу */
    public String getName() {
        return name;
    }

    /**
     * Встановлює назву одягу.
     * @param name назва
     */
    public void setName(String name) {
        this.name = name;
    }

    /** @return тип одягу */
    public String getType() {
        return type;
    }

    /**
     * Встановлює тип одягу.
     * @param type тип
     */
    public void setType(String type) {
        this.type = type;
    }

    /** @return розмір одягу */
    public String getSize() {
        return size;
    }

    /**
     * Встановлює розмір одягу.
     * @param size розмір
     */
    public void setSize(String size) {
        this.size = size;
    }

    /** @return ціна одягу */
    public double getPrice() {
        return price;
    }

    /**
     * Встановлює ціну одягу.
     * @param price ціна
     * @throws IllegalArgumentException якщо ціна не додатна
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /** @return колір одягу */
    public String getColor() {
        return color;
    }

    /**
     * Встановлює колір одягу.
     * @param color колір
     */
    public void setColor(String color) {
        this.color = color;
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
                + ", ціна: " + price
                + " грн, колір: " + color;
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


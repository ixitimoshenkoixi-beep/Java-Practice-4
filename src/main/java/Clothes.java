import java.util.Objects;

/**
 * Клас для представлення предмета одягу.
 */
public class Clothes {

    private String name;
    private String type;
    private String size;
    private double price;
    private String color;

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
                   double price, String color) {
        this.name = name;
        this.type = type;
        this.size = size;
        this.price = price;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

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

        return Double.compare(clothes.price, price) == 0
                && Objects.equals(name, clothes.name)
                && Objects.equals(type, clothes.type)
                && Objects.equals(size, clothes.size)
                && Objects.equals(color, clothes.color);
    }

    /**
     * Повертає хеш-код об'єкта.
     *
     * @return хеш-код
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, type, size, price, color);
    }
}

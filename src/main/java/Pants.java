/**
 * Дочірній клас для представлення штанів.
 * Наслідує загальні характеристики від Clothes.
 */
public class Pants extends Clothes {

    private int waistSize;
    private int length;

    /**
     * Створює об'єкт штанів.
     *
     * @param name назва
     * @param size розмір
     * @param price ціна
     * @param color колір
     * @param brand бренд
     * @param material матеріал
     * @param quantity кількість
     * @param available наявність
     * @param waistSize обхват талії в сантиметрах
     * @param length довжина в сантиметрах
     */
    public Pants(String name, String size, double price,
                 String color, String brand, String material,
                 int quantity, boolean available,
                 int waistSize, int length) {

        super(name, "Штани", size, price, color, brand,
                material, quantity, available);

        setWaistSize(waistSize);
        setLength(length);
    }

    public int getWaistSize() {
        return waistSize;
    }

    public void setWaistSize(int waistSize) {
        if (waistSize <= 0) {
            throw new IllegalArgumentException(
                    "Обхват талії повинен бути додатним."
            );
        }
        this.waistSize = waistSize;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException(
                    "Довжина повинна бути додатною."
            );
        }
        this.length = length;
    }

    /**
     * Повертає інформацію про штани.
     *
     * @return текстове представлення штанів
     */
    @Override
    public String toString() {
        return "ШТАНИ: " + super.toString()
                + ", обхват талії: " + waistSize + " см"
                + ", довжина: " + length + " см";
    }
}

/**
 * Дочірній клас для представлення сорочок.
 * Наслідує загальні характеристики від Clothes.
 */
public class Shirts extends Clothes {

    private int sleeveLength;
    private int collarSize;

    /**
     * Створює об'єкт сорочки.
     *
     * @param name назва
     * @param size розмір
     * @param price ціна
     * @param color колір
     * @param brand бренд
     * @param material матеріал
     * @param quantity кількість
     * @param available наявність
     * @param sleeveLength довжина рукава в сантиметрах
     * @param collarSize розмір коміра в сантиметрах
     */
    public Shirts(String name, String size, double price,
                  String color, String brand, String material,
                  int quantity, boolean available,
                  int sleeveLength, int collarSize) {

        super(name, "Сорочка", size, price, color, brand,
                material, quantity, available);

        setSleeveLength(sleeveLength);
        setCollarSize(collarSize);
    }

    public int getSleeveLength() {
        return sleeveLength;
    }

    public void setSleeveLength(int sleeveLength) {
        if (sleeveLength <= 0) {
            throw new IllegalArgumentException(
                    "Довжина рукава повинна бути додатною."
            );
        }
        this.sleeveLength = sleeveLength;
    }

    public int getCollarSize() {
        return collarSize;
    }

    public void setCollarSize(int collarSize) {
        if (collarSize <= 0) {
            throw new IllegalArgumentException(
                    "Розмір коміра повинен бути додатним."
            );
        }
        this.collarSize = collarSize;
    }

    /**
     * Повертає інформацію про сорочку.
     *
     * @return текстове представлення сорочки
     */
    @Override
    public String toString() {
        return "СОРОЧКА: " + super.toString()
                + ", довжина рукава: " + sleeveLength + " см"
                + ", розмір коміра: " + collarSize + " см";
    }
}

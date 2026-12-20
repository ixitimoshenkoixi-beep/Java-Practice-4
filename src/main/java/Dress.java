/**
 * Клас сукні.
 * Розширює базовий клас Clothes.
 */
public class Dress extends Clothes {

    private int length;
    private String style;

    /**
     * Створює об'єкт сукні.
     */
    public Dress(String name, String size, double price,
                 String color, String brand, String material,
                 int quantity, boolean available,
                 int length, String style) {

        super(name, "Сукня", size, price, color,
                brand, material, quantity, available);

        setLength(length);
        setStyle(style);
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException(
                    "Довжина сукні повинна бути більшою за 0");
        }
        this.length = length;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        if (style == null || style.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Фасон не може бути порожнім");
        }
        this.style = style.trim();
    }

    @Override
    public String toString() {
        return "СУКНЯ: " + super.toString()
                + ", довжина: " + length + " см"
                + ", фасон: " + style;
    }
}

/**
 * Клас куртки.
 * Розширює базовий клас Clothes.
 */
public class Jacket extends Clothes {

    private String season;
    private String insulationType;

    /**
     * Створює об'єкт куртки.
     */
    public Jacket(String name, String size, double price,
                  String color, String brand, String material,
                  int quantity, boolean available,
                  String season, String insulationType) {

        super(name, "Куртка", size, price, color,
                brand, material, quantity, available);

        setSeason(season);
        setInsulationType(insulationType);
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        if (season == null || season.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Сезон не може бути порожнім");
        }
        this.season = season.trim();
    }

    public String getInsulationType() {
        return insulationType;
    }

    public void setInsulationType(String insulationType) {
        if (insulationType == null ||
                insulationType.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Тип утеплювача не може бути порожнім");
        }
        this.insulationType = insulationType.trim();
    }

    @Override
    public String toString() {
        return "КУРТКА: " + super.toString()
                + ", сезон: " + season
                + ", утеплювач: " + insulationType;
    }
}

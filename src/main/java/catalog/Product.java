
package catalog;

public class Product {

    private final String code;
    private final String name;
    private final String category;
    private final double price;
    private final int stock;

    public Product(String code, String name,
                   String category, double price, int stock) {

        this.code = validateText(code, "Код");
        this.name = validateText(name, "Название");
        this.category = validateText(category, "Категория");

        if (!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException(
                    "Некорректная цена");
        }

        if (stock < 0) {
            throw new IllegalArgumentException(
                    "Количество не может быть отрицательным");
        }

        this.price = price;
        this.stock = stock;
    }

    private static String validateText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    field + " не может быть пустым");
        }

        if (value.contains(";") ||
                value.contains("\n") ||
                value.contains("\r")) {
            throw new IllegalArgumentException(
                    field + " содержит запрещенные символы");
        }

        return value.trim();
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        return code + " | " + name + " | " + category
                + " | Цена: " + price
                + " | Остаток: " + stock;
    }
}

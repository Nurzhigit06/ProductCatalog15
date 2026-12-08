
package catalog;

import java.util.*;
import java.util.stream.Collectors;

public class ProductService {

    private final Map<String, Product> byCode = new HashMap<>();

    private static final Comparator<Product> BY_PRICE =
            Comparator.comparingDouble(Product::getPrice)
                    .reversed();

    private static final Comparator<Product> BY_NAME =
            Comparator.comparing(Product::getName);

    // Добавление товара
    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Товар не указан");
        }

        if (byCode.putIfAbsent(product.getCode(), product) != null) {
            throw new IllegalArgumentException(
                    "Код уже существует: " + product.getCode());
        }
    }

    // Поиск товара по коду
    public Product findByCode(String code) {
        return byCode.get(code);
    }

    // Список всех товаров
    public List<Product> listAll() {
        return new ArrayList<>(byCode.values());
    }

    // Сортировка по цене по убыванию
    public List<Product> sortByPrice() {
        return byCode.values().stream()
                .sorted(BY_PRICE)
                .toList();
    }

    // Сортировка по названию
    public List<Product> sortByName() {
        return byCode.values().stream()
                .sorted(BY_NAME)
                .toList();
    }

    // Товары в наличии
    public List<Product> inStock() {
        return byCode.values().stream()
                .filter(p -> p.getStock() > 0)
                .sorted(BY_PRICE)
                .toList();
    }

    // Общая стоимость остатков
    public double totalValue() {
        return byCode.values().stream()
                .mapToDouble(p -> p.getPrice() * p.getStock())
                .sum();
    }

    // Группировка по категориям
    public Map<String, Long> groupByCategory() {
        return byCode.values().stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.counting()));
    }
}

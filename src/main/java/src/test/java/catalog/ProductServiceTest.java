
package catalog;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ProductServiceTest {

    // Тест 1. Успешное добавление товара
    @Test
    void addsProductSuccessfully() {

        ProductService service = new ProductService();

        Product product = new Product(
                "P1", "Tea", "Food", 150, 10);

        service.addProduct(product);

        assertEquals(1, service.listAll().size());
        assertEquals(product, service.findByCode("P1"));
    }

    // Тест 2. Запрет повторного кода
    @Test
    void rejectsDuplicateCode() {

        ProductService service = new ProductService();

        service.addProduct(new Product(
                "P1", "Tea", "Food", 150, 10));

        assertThrows(IllegalArgumentException.class, () ->
                service.addProduct(new Product(
                        "P1", "Milk", "Food", 200, 3)));

        assertEquals(1, service.listAll().size());
        assertEquals("Tea",
                service.findByCode("P1").getName());
    }

    // Тест 3. Запрет отрицательной цены
    @Test
    void rejectsNegativePrice() {

        assertThrows(IllegalArgumentException.class, () ->
                new Product("P1", "Tea", "Food", -1, 10));
    }

    // Тест 4. Запрет отрицательного остатка
    @Test
    void rejectsNegativeStock() {

        assertThrows(IllegalArgumentException.class, () ->
                new Product("P1", "Tea", "Food", 150, -5));
    }

    // Тест 5. Сортировка и статистика
    @Test
    void checksStatistics() {

        ProductService service = new ProductService();

        service.addProduct(new Product(
                "P1", "Tea", "Food", 150, 10));

        service.addProduct(new Product(
                "P2", "Milk", "Food", 200, 3));

        service.addProduct(new Product(
                "P3", "Pen", "Office", 300, 0));

        assertEquals(2100.0, service.totalValue(), 0.001);

        assertEquals("P3",
                service.sortByPrice().get(0).getCode());

        assertEquals("Milk",
                service.sortByName().get(0).getName());

        assertEquals(2, service.inStock().size());

        assertEquals(2L,
                service.groupByCategory().get("Food").longValue());
    }

    // Тест 6. Сохранение и загрузка CSV
    @Test
    void savesAndLoadsProducts(@TempDir Path tempDir)
            throws IOException {

        ProductService service = new ProductService();

        service.addProduct(new Product(
                "P1", "Tea", "Food", 150, 10));

        CsvStorage storage = new CsvStorage(
                tempDir.resolve("products.csv"));

        storage.save(service);

        ProductService restored = new ProductService();

        storage.load(restored);

        assertEquals(1, restored.listAll().size());

        assertEquals("Tea",
                restored.findByCode("P1").getName());
    }
}

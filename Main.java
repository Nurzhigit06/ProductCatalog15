
package catalog;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ProductService service = new ProductService();
        CsvStorage storage = new CsvStorage(
                Path.of("products.csv"));

        Scanner scanner = new Scanner(System.in);

        // Загрузка товаров при запуске
        try {
            storage.load(service);

            System.out.println("Загружено товаров: "
                    + service.listAll().size());

        } catch (IOException e) {
            System.out.println("Ошибка загрузки: "
                    + e.getMessage());
        }

        while (true) {

            printMenu();

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {

                    case "1":
                        System.out.print("Введите код: ");
                        String code = scanner.nextLine();

                        System.out.print("Введите название: ");
                        String name = scanner.nextLine();

                        System.out.print("Введите категорию: ");
                        String category = scanner.nextLine();

                        System.out.print("Введите цену: ");
                        double price = Double.parseDouble(
                                scanner.nextLine());

                        System.out.print("Введите количество: ");
                        int stock = Integer.parseInt(
                                scanner.nextLine());

                        service.addProduct(new Product(
                                code, name, category, price, stock));

                        System.out.println("Товар успешно добавлен!");
                        break;

                    case "2":
                        System.out.print("Введите код товара: ");

                        Product product = service.findByCode(
                                scanner.nextLine().trim());

                        if (product != null) {
                            System.out.println(product);
                        } else {
                            System.out.println("Товар не найден.");
                        }
                        break;

                    case "3":
                        printProducts(service.listAll());
                        break;

                    case "4":
                        printProducts(service.sortByPrice());
                        break;

                    case "5":
                        printProducts(service.sortByName());
                        break;

                    case "6":
                        printProducts(service.inStock());
                        break;

                    case "7":
                        System.out.println(
                                "Общая стоимость остатков: "
                                        + service.totalValue());
                        break;

                    case "8":
                        System.out.println(
                                service.groupByCategory());
                        break;

                    case "9":
                        storage.save(service);
                        System.out.println("Данные сохранены!");
                        break;

                    case "0":
                        storage.save(service);
                        System.out.println("Программа завершена.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Неверный пункт меню.");
                }

            } catch (IllegalArgumentException | IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== КАТАЛОГ ТОВАРОВ ===");
        System.out.println("1. Добавить товар");
        System.out.println("2. Найти товар по коду");
        System.out.println("3. Показать все товары");
        System.out.println("4. Сортировка по цене");
        System.out.println("5. Сортировка по названию");
        System.out.println("6. Товары в наличии");
        System.out.println("7. Общая стоимость остатков");
        System.out.println("8. Группировка по категориям");
        System.out.println("9. Сохранить в CSV");
        System.out.println("0. Выход");
        System.out.print("Выберите действие: ");
    }

    private static void printProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("Список товаров пуст.");
        } else {
            products.forEach(System.out::println);
        }
    }
}

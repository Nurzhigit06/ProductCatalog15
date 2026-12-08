
package catalog;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvStorage {

    private final Path path;

    public CsvStorage(Path path) {
        this.path = path;
    }

    // Сохранение товаров
    public void save(ProductService service) throws IOException {
        List<String> lines = new ArrayList<>();

        for (Product p : service.listAll()) {
            lines.add(p.getCode() + ";"
                    + p.getName() + ";"
                    + p.getCategory() + ";"
                    + p.getPrice() + ";"
                    + p.getStock());
        }

        Files.write(path, lines, StandardCharsets.UTF_8);
    }

    // Загрузка товаров
    public void load(ProductService service) throws IOException {

        if (Files.notExists(path)) {
            return;
        }

        List<String> lines = Files.readAllLines(
                path, StandardCharsets.UTF_8);

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);

            if (line.isBlank()) {
                continue;
            }

            try {
                String[] fields = line.split(";", -1);

                if (fields.length != 5) {
                    throw new IllegalArgumentException(
                            "Неверное количество полей");
                }

                Product product = new Product(
                        fields[0],
                        fields[1],
                        fields[2],
                        Double.parseDouble(fields[3]),
                        Integer.parseInt(fields[4])
                );

                service.addProduct(product);

            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Ошибка в строке " + (i + 1)
                                + ": " + e.getMessage());
            }
        }
    }
}

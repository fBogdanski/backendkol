package org.example.kol.db;


import org.example.kol.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.io.File;
import java.io.FileInputStream;

@Component
public class DatabaseLoader implements CommandLineRunner {

    private final ImportService importService;
    private final ProductRepository productRepository;

    public DatabaseLoader(ImportService importService, ProductRepository productRepository) {
        this.importService = importService;
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Sprawdzanie stanu bazy danych...");

        if (productRepository.count() == 0) {
            System.out.println("Baza jest pusta. Rozpoczynanie importu z CSV...");

            File file = new File("/data/products.csv");
            if (file.exists()) {
                try (FileInputStream fis = new FileInputStream(file)) {
                    importService.importCsv(fis);
                    System.out.println("Import zakończony sukcesem!");
                }
            } else {
                System.out.println("Błąd: Nie znaleziono pliku w /data/products.csv");
            }
        } else {
            System.out.println("Baza zawiera już dane. Pomijanie importu.");
        }
    }
}

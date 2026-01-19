package org.example.kol.db;

import com.opencsv.bean.CsvToBeanBuilder;
import org.example.kol.dto.ProductCsvDTO;
import org.example.kol.entity.Product;
import org.springframework.stereotype.Service;
import org.example.kol.repository.ProductRepository;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ImportService {

    private final ProductRepository productRepository;

    public ImportService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void importCsv(InputStream is) {
        try (Reader reader = new InputStreamReader(is)) {
            List<ProductCsvDTO> csvDtos = new CsvToBeanBuilder<ProductCsvDTO>(reader)
                    .withType(ProductCsvDTO.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build()
                    .parse();

            List<Product> entities = csvDtos.stream()
                    .map(dto -> Product.builder()
                            .name(dto.getName())
                            .sku(dto.getSku())
                            .price(dto.getPrice())
                            .inStock(parseBooleanSafe(String.valueOf(dto.getInStock())))
                            .build())
                    .collect(Collectors.toList());

            productRepository.saveAll(entities);
            System.out.println("Pomyślnie zaimportowano " + entities.size() + " produktów z pliku CSV.");

        } catch (Exception e) {
            throw new RuntimeException("Błąd podczas importu CSV: " + e.getMessage());
        }
    }

    private Boolean parseBooleanSafe(String value) {
        if (value == null) return false;
        String v = value.trim().toLowerCase();
        return v.equals("true") || v.equals("yes") || v.equals("1") || v.equals("tak");
    }
}

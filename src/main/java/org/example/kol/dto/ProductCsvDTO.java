package org.example.kol.dto;

import com.opencsv.bean.CsvBindByName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductCsvDTO {
    @CsvBindByName(column = "Name")
    private String name;

    @CsvBindByName(column = "SKU")
    private String sku;

    @CsvBindByName(column = "Price")
    private int price;

    @CsvBindByName(column = "InStock")
    private Boolean inStock;

}

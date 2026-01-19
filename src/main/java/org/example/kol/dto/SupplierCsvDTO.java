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
public class SupplierCsvDTO {
    @CsvBindByName(column = "CompanyName")
    private String companyName;

    @CsvBindByName(column = "Nip")
    private String nip;

    @CsvBindByName(column = "City")
    private int city;

}

package org.example.kol.entity;

import org.springframework.data.annotation.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import com.opencsv.bean.CsvBindByName;

@Data
@Document(collection = "dostawcy")
public class Supplier {
    @Id
    private String id;
    private String CompanyName;
    private String nip;
    private String city;
}

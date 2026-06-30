package re.edu.warehouseservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stock_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long medicineId; // map với ID thuốc bên pharmacy-service

    private String medicineName;

    private Integer quantityInStock;
}

package re.edu.pharmacyservice.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockResponseDTO {
    private Long medicineId;
    private String medicineName;
    private Integer quantityInStock;
    private Boolean available;
}


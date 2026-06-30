package re.edu.pharmacyservice.service.impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import re.edu.pharmacyservice.dto.response.StockResponseDTO;
import re.edu.pharmacyservice.service.IWarehouseClientService;

@Service
@RequiredArgsConstructor
public class WarehouseClientServiceImpl implements IWarehouseClientService {

    private final RestTemplate restTemplate;

    @Value("${warehouse-service.url}")
    private String warehouseServiceUrl;

    @Override
    @CircuitBreaker(name = "warehouseCB", fallbackMethod = "checkWarehouseFallback")
    public StockResponseDTO checkStock(Long medicineId) {
        String url = warehouseServiceUrl + "/api/v1/stock/" + medicineId;

        return restTemplate.getForObject(url, StockResponseDTO.class);
    }

    // Hàm fallback
    public StockResponseDTO checkWarehouseFallback(Long medicineId, Throwable t) {
        System.err.println("-> [Circuit Breaker - warehouseCB] Không thể kết nối Kho Trung Tâm. Lỗi gốc: "
                + t.getMessage());

        // Trả về trạng thái "không xác định được tồn kho"
        return StockResponseDTO.builder()
                .medicineId(medicineId)
                .medicineName("UNKNOWN")
                .quantityInStock(0)
                .available(false)
                .build();
    }
}

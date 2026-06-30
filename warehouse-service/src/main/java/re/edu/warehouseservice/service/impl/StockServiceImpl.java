package re.edu.warehouseservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import re.edu.warehouseservice.dto.response.StockResponseDTO;
import re.edu.warehouseservice.entity.StockItem;
import re.edu.warehouseservice.repository.IStockItemRepository;
import re.edu.warehouseservice.service.IStockService;

@Service
@RequiredArgsConstructor
public class StockServiceImpl implements IStockService {

    private final IStockItemRepository stockItemRepository;

    @Override
    public StockResponseDTO checkStock(Long medicineId) {
        StockItem stockItem = stockItemRepository.findByMedicineId(medicineId)
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy thông tin tồn kho cho thuốc ID: " + medicineId));

        return StockResponseDTO.builder()
                .medicineId(stockItem.getMedicineId())
                .medicineName(stockItem.getMedicineName())
                .quantityInStock(stockItem.getQuantityInStock())
                .available(stockItem.getQuantityInStock() > 0)
                .build();
    }
}

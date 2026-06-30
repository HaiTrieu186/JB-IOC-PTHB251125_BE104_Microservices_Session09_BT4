package re.edu.warehouseservice.service;

import re.edu.warehouseservice.dto.response.StockResponseDTO;

public interface IStockService {
    StockResponseDTO checkStock(Long medicineId);
}

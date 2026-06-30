package re.edu.pharmacyservice.service;

import re.edu.pharmacyservice.dto.response.StockResponseDTO;

public interface IWarehouseClientService {
    StockResponseDTO checkStock(Long medicineId);
}

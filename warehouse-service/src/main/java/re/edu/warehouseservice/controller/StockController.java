package re.edu.warehouseservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.edu.warehouseservice.dto.response.StockResponseDTO;
import re.edu.warehouseservice.service.IStockService;

@RestController
@RequestMapping("/api/v1/stock")
@RequiredArgsConstructor
public class StockController {

    private final IStockService stockService;

    @GetMapping("/{medicineId}")
    public ResponseEntity<StockResponseDTO> checkStock(@PathVariable Long medicineId) {
        StockResponseDTO response = stockService.checkStock(medicineId);
        return ResponseEntity.ok(response);
    }
}

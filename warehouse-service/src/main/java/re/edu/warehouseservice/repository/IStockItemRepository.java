package re.edu.warehouseservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import re.edu.warehouseservice.entity.StockItem;

import java.util.Optional;

@Repository
public interface IStockItemRepository extends JpaRepository<StockItem, Long> {
    Optional<StockItem> findByMedicineId(Long medicineId);
}

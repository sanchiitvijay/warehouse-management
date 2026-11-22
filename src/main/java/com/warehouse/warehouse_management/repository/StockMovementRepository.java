package com.warehouse.warehouse_management.repository;

import com.warehouse.warehouse_management.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

public interface StockMovementRepository extends JpaRepository<StockMovement, UUID> {
    <T> ScopedValue<T> findByProduct_Id(UUID productId);

    List<StockMovement> findByProductIdOrderByCreatedAtDesc(UUID productId);

    List<StockMovement> findBySourceWarehouseIdOrDestinationWarehouseIdOrderByCreatedAtDesc(UUID warehouseId, UUID warehouseId1);
}

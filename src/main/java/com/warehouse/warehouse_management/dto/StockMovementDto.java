package com.warehouse.warehouse_management.dto;

import com.warehouse.warehouse_management.entity.Product;
import com.warehouse.warehouse_management.entity.Warehouse;
import com.warehouse.warehouse_management.entity.type.StockMovementType;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class StockMovementDto {
    UUID id;
    ProductDto product;
    UUID productId;
    WarehouseDto sourceWarehouse;
    UUID sourceWarehouseId;
    WarehouseDto destinationWarehouse;
    UUID destinationWarehouseId;
    Integer quantity;
    String remarks;
    StockMovementType movementType;
    LocalDateTime createdAt;
}

package com.warehouse.warehouse_management.dto;

import com.warehouse.warehouse_management.entity.Supplier;
import com.warehouse.warehouse_management.entity.Warehouse;
import com.warehouse.warehouse_management.entity.type.PurchaseOrderStatusType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class PurchaseOrderDto {
    UUID id;
    Supplier supplier;
    UUID supplierId;
    Warehouse warehouse;
    UUID warehouseId;
    String orderNumber;
    LocalDateTime orderDate;
    LocalDateTime expectedDeliveryDate;
    PurchaseOrderStatusType status;
    BigDecimal totalAmount;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}

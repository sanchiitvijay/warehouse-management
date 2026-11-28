package com.warehouse.warehouse_management.dto;

import com.warehouse.warehouse_management.entity.Product;
import com.warehouse.warehouse_management.entity.PurchaseOrder;

import java.math.BigDecimal;
import java.util.UUID;

public class PurchaseOrderItemDto {
    UUID id;
    PurchaseOrder purchaseOrder;
    UUID purchaseOrderId;
    Product product;
    UUID productId;
    Integer quantity;
    Integer receivedQuantity;
    BigDecimal unitPrice;
    BigDecimal subtotal;
}

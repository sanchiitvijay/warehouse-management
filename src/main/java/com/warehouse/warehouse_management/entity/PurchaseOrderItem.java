package com.warehouse.warehouse_management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "purchase_order_item_table",
        uniqueConstraints = {@UniqueConstraint(name="uniqueMail", columnNames = {"email"})}
)
public class PurchaseOrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @ManyToOne
    PurchaseOrder purchaseOrder;

    @OneToMany
    Product product;

    Integer quantity;

    Integer receivedQuantity;

    BigDecimal unitPrice;

    BigDecimal subtotal;
}

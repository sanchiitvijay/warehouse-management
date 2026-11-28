package com.warehouse.warehouse_management.entity;

import com.warehouse.warehouse_management.entity.type.PurchaseOrderStatusType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "purchase_order_table",
        uniqueConstraints = {@UniqueConstraint(name="uniqueMail", columnNames = {"email"})}
)
public class PurchaseOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @ManyToOne
    Supplier supplier;

    @ManyToOne
    Warehouse warehouse;

    String orderNumber;

    LocalDateTime orderDate;

    LocalDateTime expectedDeliveryDate;

    PurchaseOrderStatusType status;

    BigDecimal totalAmount;

    @CreationTimestamp
    @Column(updatable = false)
    LocalDateTime createdAt;

    @UpdateTimestamp
    LocalDateTime updatedAt;
}

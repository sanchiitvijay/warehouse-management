package com.warehouse.warehouse_management.entity;

import com.warehouse.warehouse_management.entity.type.StockMovementType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "stock_movement_table"
//    uniqueConstraints = {@UniqueConstraint(name="uniqueCode", columnNames = {"code"})}
)
public class StockMovement {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    public Product product;

    @OneToOne
    public Warehouse sourceWarehouse;

    @OneToOne
    public Warehouse destinationWarehouse;

    public Integer quantity;

    public String remarks;

    public StockMovementType movementType;

    @CreationTimestamp
    @Column(updatable = false)
    public LocalDateTime createdAt;
}

package com.warehouse.warehouse_management.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class WarehouseDto {
    private UUID id;
    String name;
    String code;
    String location;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;
}

package com.warehouse.warehouse_management.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public class SupplierDto {
    public UUID id;
    String name;
    String email;
    String phone;
    String address;
    LocalDateTime createdAt;
    LocalDateTime updatedAt;

}

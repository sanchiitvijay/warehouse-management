package com.warehouse.warehouse_management.controller;

import com.warehouse.warehouse_management.dto.StockMovementDto;
import com.warehouse.warehouse_management.service.StockMovementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/stock-movement")
@RequiredArgsConstructor
public class StockMovementController {
    private final StockMovementService stockMovementService;

    @PostMapping("/inward")
    public ResponseEntity<StockMovementDto> receiveStock(@RequestBody StockMovementDto body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stockMovementService.receiveStock(body));
    }

    @PostMapping("/outward")
    public ResponseEntity<StockMovementDto> dispatchStock(@RequestBody StockMovementDto body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stockMovementService.dispatchStock(body));
    }

    @PostMapping("/transfer")
    public ResponseEntity<StockMovementDto> transferStock(@RequestBody StockMovementDto body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stockMovementService.transferStock(body));
    }

    @PostMapping("/adjustment")
    public ResponseEntity<StockMovementDto> adjustStock(@RequestBody StockMovementDto body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stockMovementService.adjustStock(body));
    }

    @GetMapping("/")
    public ResponseEntity<List<StockMovementDto>> getAllStocks(){
        return ResponseEntity.ok(stockMovementService.getAllStocks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockMovementDto> getStockById(
            @PathVariable UUID id
            ) {
        return ResponseEntity.ok(stockMovementService.getStockById(id));
    }

@GetMapping("/product/{productId}")
public ResponseEntity<List<StockMovementDto>> getStockByProductId(
        @PathVariable UUID productId
) {
    return ResponseEntity.ok(stockMovementService.getStockByProductId(productId));
}

@GetMapping("/warehouse/{warehouseId}")
public ResponseEntity<List<StockMovementDto>> getStockByWarehouseId(
        @PathVariable UUID warehouseId
) {
    return ResponseEntity.ok(stockMovementService.getStockByWarehouseId(warehouseId));
}
}

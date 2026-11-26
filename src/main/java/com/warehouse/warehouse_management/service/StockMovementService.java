package com.warehouse.warehouse_management.service;

import com.warehouse.warehouse_management.dto.StockMovementDto;
import com.warehouse.warehouse_management.entity.Inventory;
import com.warehouse.warehouse_management.entity.Product;
import com.warehouse.warehouse_management.entity.StockMovement;
import com.warehouse.warehouse_management.entity.Warehouse;
import com.warehouse.warehouse_management.entity.type.StockMovementType;
import com.warehouse.warehouse_management.repository.InventoryRepository;
import com.warehouse.warehouse_management.repository.ProductRepository;
import com.warehouse.warehouse_management.repository.StockMovementRepository;
import com.warehouse.warehouse_management.repository.WarehouseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StockMovementService {
    private final StockMovementRepository stockMovementRepository;
    private final ProductRepository productRepository;
    private final WarehouseRepository warehouseRepository;
    private final InventoryRepository inventoryRepository;
    private final ModelMapper modelMapper;

    public StockMovementDto receiveStock(StockMovementDto dto) {
        if(dto.getQuantity() < 0) {
            throw new RuntimeException("Quantity should not be negative");
        }
        Product product = productRepository.getProductById(dto.getProductId());
        Warehouse dest = warehouseRepository.getWarehousesById(dto.getDestinationWarehouseId());
        addStock(product, dest, dto.getQuantity());
        return saveMovement(dto, product, null, dest, StockMovementType.INWARD);
    }

    public StockMovementDto dispatchStock(StockMovementDto dto) {
        if(dto.getQuantity() < 0) {
            throw new RuntimeException("Quantity should not be negative");
        }
        Product product = productRepository.getProductById(dto.getProductId());
        Warehouse src = warehouseRepository.getWarehousesById(dto.getSourceWarehouseId());
        removeStock(product, src, dto.getQuantity());
        return saveMovement(dto, product,src, null, StockMovementType.OUTWARD);
    }

    @Transactional
    public StockMovementDto transferStock(StockMovementDto dto) {
        if(dto.getQuantity() < 0) {
            throw new RuntimeException("Quantity should not be negative");
        }
        if(dto.getDestinationWarehouseId() == dto.getSourceWarehouseId()) {
            throw new RuntimeException("Movement within same warehouse");
        }
        Product product = productRepository.getProductById(dto.getProductId());
        Warehouse src = warehouseRepository.getWarehousesById(dto.getSourceWarehouseId());
        Warehouse dest = warehouseRepository.getWarehousesById(dto.getDestinationWarehouseId());
        addStock(product, dest, dto.getQuantity());
        removeStock(product, src, dto.getQuantity());
        return saveMovement(dto, product, src, dest, StockMovementType.TRANSFER);
    }

    public StockMovementDto adjustStock(StockMovementDto dto) {
        if(dto.getQuantity() < 0) {
            throw new RuntimeException("Quantity should not be negative");
        }
        Product product = productRepository.getProductById(dto.getProductId());
        Warehouse src = warehouseRepository.getWarehousesById(dto.getSourceWarehouseId());
        setStock(product, src, dto.getQuantity());
        return saveMovement(dto, product, src, null, StockMovementType.ADJUSTMENT);
    }

    public List<StockMovementDto> getAllStocks(){
        return stockMovementRepository.findAll()
                .stream()
                .map(stockMovement -> modelMapper.map(stockMovement, StockMovementDto.class))
                .toList();
    }

    public StockMovementDto getStockById(UUID id){
        StockMovement stock = stockMovementRepository.findById(id).orElseThrow(() -> new RuntimeException("Stock movement not found"));
        return modelMapper.map(stock, StockMovementDto.class);
    }

    public List<StockMovementDto> getStockByProductId(UUID productId){
        return stockMovementRepository.findByProductIdOrderByCreatedAtDesc(productId).stream()
                .map(m -> modelMapper.map(m, StockMovementDto.class))
                .toList();

    }

    public List<StockMovementDto> getStockByWarehouseId(UUID warehouseId){
        return stockMovementRepository
                .findBySourceWarehouseIdOrDestinationWarehouseIdOrderByCreatedAtDesc(
                        warehouseId, warehouseId).stream()
                .map(m -> modelMapper.map(m, StockMovementDto.class))
                .toList();

    }

    //helper

    private void addStock(Product product, Warehouse warehouse, int qty) {
        Inventory inv = findOrCreate(product, warehouse);
        inv.setQuantity(inv.getQuantity() + qty);
        inventoryRepository.save(inv);
    }

    private void removeStock(Product product, Warehouse warehouse, int qty) {
        Inventory inv = inventoryRepository
                .findByProductIdAndWarehouseId(product.getId(), warehouse.getId())
                .orElseThrow(() -> new RuntimeException("Insufficient stock"));
        int remaining = inv.getQuantity() - qty;
        if(remaining < 0) {
            throw new RuntimeException(("Insuficient Stock"));
        }
        inv.setQuantity(remaining);
        inventoryRepository.save(inv);
    }

    private void setStock(Product product, Warehouse warehouse, int qty) {
        Inventory inv = findOrCreate(product, warehouse);
        inv.setQuantity(qty);
        inventoryRepository.save(inv);
    }

    private Inventory findOrCreate(Product product, Warehouse warehouse) {
        return inventoryRepository
                .findByProductIdAndWarehouseId(product.getId(), warehouse.getId())
                .orElseGet(() -> inventoryRepository.save(
                        new Inventory(null, product, warehouse, 0, null, null)));
    }

    private StockMovementDto saveMovement(StockMovementDto dto, Product product,
                                          Warehouse source, Warehouse dest, StockMovementType type) {
        StockMovement movement = new StockMovement();
        movement.setProduct(product);
        movement.setSourceWarehouse(source);
        movement.setDestinationWarehouse(dest);
        movement.setQuantity(dto.getQuantity());
        movement.setRemarks(dto.getRemarks());
        movement.setMovementType(type); // set by server, not client
        return modelMapper.map(stockMovementRepository.save(movement), StockMovementDto.class);
    }

}

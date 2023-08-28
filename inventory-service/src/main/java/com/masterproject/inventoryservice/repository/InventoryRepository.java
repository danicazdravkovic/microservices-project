package com.masterproject.inventoryservice.repository;

import com.masterproject.inventoryservice.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {
//    Optional findBySkuCodeIn(List<String> skuCode);
    List<Inventory> findBySkuCodeIn(List<String> skuCode);

}

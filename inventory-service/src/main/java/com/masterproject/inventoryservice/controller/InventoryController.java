package com.masterproject.inventoryservice.controller;

import com.masterproject.inventoryservice.dto.InventoryResponse;
import com.masterproject.inventoryservice.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    //kada hocemo da vratimo proizvode sa vise sku kodova
    //http://localhost:8082/api/invenotry/iphone-13,iphone-13-red
    //http://localhost:8082/api/invenotry?skuCode=iphone-13& skuCode=iphone-13-red

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<InventoryResponse> isInStock(@RequestParam List<String> skuCode) {
        return inventoryService.isInStock(skuCode);
    }

}

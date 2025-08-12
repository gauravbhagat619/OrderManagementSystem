package com.bhagat.productinventoryservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bhagat.productinventoryservice.service.InventoryService;

@RestController
@RequestMapping("api/inventory")
public class InventoryController {
	
	@Autowired
    private InventoryService inventoryService;

    @GetMapping("/check/{productId}/{quantity}")
    public ResponseEntity<Boolean> checkStock(
            @PathVariable Long productId,
            @PathVariable int quantity) {
        return ResponseEntity.ok(inventoryService.checkStock(productId, quantity));
    }

    @PostMapping("/reserve/{productId}/{quantity}")
    public ResponseEntity<String> reserveStock(
            @PathVariable Long productId,
            @PathVariable int quantity) {
        inventoryService.reserveStock(productId, quantity);
        return ResponseEntity.ok("Stock reserved successfully");
    }

    @PostMapping("/release/{productId}/{quantity}")
    public ResponseEntity<String> releaseStock(
            @PathVariable Long productId,
            @PathVariable int quantity) {
        inventoryService.releaseStock(productId, quantity);
        return ResponseEntity.ok("Stock released successfully");
    }

    @PostMapping("/deduct/{productId}/{quantity}")
    public ResponseEntity<String> deductStock(
            @PathVariable Long productId,
            @PathVariable int quantity) {
        inventoryService.deductStock(productId, quantity);
        return ResponseEntity.ok("Stock deducted successfully");
    }
    
    @PostMapping("/add/{productId}/{quantity}")
    public ResponseEntity<String> addStock(@PathVariable Long productId, @PathVariable int quantity) {
        inventoryService.addStock(productId, quantity);
        return ResponseEntity.ok("Stock added successfully");
    }

}

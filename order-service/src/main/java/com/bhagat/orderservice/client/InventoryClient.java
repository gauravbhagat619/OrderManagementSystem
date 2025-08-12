package com.bhagat.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "inventory-service", url = "http://localhost:8084/api/inventory")
public interface InventoryClient {
	
	@GetMapping("/check/{productId}/{quantity}")
    Boolean checkStock(@PathVariable Long productId, @PathVariable int quantity);

    @PostMapping("/reserve/{productId}/{quantity}")
    String reserveStock(@PathVariable Long productId, @PathVariable int quantity);

    @PostMapping("/release/{productId}/{quantity}")
    String releaseStock(@PathVariable Long productId, @PathVariable int quantity);

    @PostMapping("/deduct/{productId}/{quantity}")
    String deductStock(@PathVariable Long productId, @PathVariable int quantity);
    
}

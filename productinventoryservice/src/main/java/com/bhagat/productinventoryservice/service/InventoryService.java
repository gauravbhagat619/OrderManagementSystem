package com.bhagat.productinventoryservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhagat.productinventoryservice.entity.Inventory;
import com.bhagat.productinventoryservice.repository.InventoryRepository;

@Service
public class InventoryService {

	@Autowired
	private InventoryRepository inventoryRepository;

	public boolean checkStock(Long productId, int quantity) {
		Inventory inv = inventoryRepository.findByProductId(productId)
				.orElseThrow(() -> new RuntimeException("Product not found in inventory"));
		return inv.getAvailableQuantity() >= quantity;
	}

	public void reserveStock(Long productId, int quantity) {
		Inventory inv = inventoryRepository.findByProductId(productId)
				.orElseThrow(() -> new RuntimeException("Product not found in inventory"));
		if (inv.getAvailableQuantity() < quantity) {
			throw new RuntimeException("Not enough stock");
		}
		inv.setAvailableQuantity(inv.getAvailableQuantity() - quantity);
		inv.setReservedQuantity(inv.getReservedQuantity() + quantity);
		inventoryRepository.save(inv);
	}

	public void releaseStock(Long productId, int quantity) {
		Inventory inv = inventoryRepository.findByProductId(productId)
				.orElseThrow(() -> new RuntimeException("Product not found in inventory"));
		inv.setAvailableQuantity(inv.getAvailableQuantity() + quantity);
		inv.setReservedQuantity(inv.getReservedQuantity() - quantity);
		inventoryRepository.save(inv);
	}
	
	public void deductStock(Long productId, int quantity) {
        Inventory inv = inventoryRepository.findByProductId(productId)
            .orElseThrow(() -> new RuntimeException("Product not found in inventory"));
        inv.setAvailableQuantity(inv.getAvailableQuantity() - quantity);
        inventoryRepository.save(inv);
    }
	
	public void addStock(Long productId, int quantity) {
        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseGet(() -> {
                    Inventory newInventory = new Inventory();
                    newInventory.setProductId(productId);
                    newInventory.setReservedQuantity(0);
                    return newInventory;
                });

        inventory.setAvailableQuantity(inventory.getAvailableQuantity() + quantity);
        inventoryRepository.save(inventory);
    }

}

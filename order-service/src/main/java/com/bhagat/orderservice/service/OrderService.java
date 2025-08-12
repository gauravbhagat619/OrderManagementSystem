package com.bhagat.orderservice.service;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhagat.orderservice.client.CustomerClient;
import com.bhagat.orderservice.client.ProductClient;
import com.bhagat.orderservice.client.InventoryClient;
import com.bhagat.orderservice.dto.CustomerDTO;
import com.bhagat.orderservice.dto.ProductDTO;
import com.bhagat.orderservice.model.Order;
import com.bhagat.orderservice.repository.OrderRepository;

@Service
public class OrderService {

	private final OrderRepository orderRepository;
	private final CustomerClient customerClient;
	private final ProductClient productClient;
	private final InventoryClient inventoryClient;

	@Autowired
	public OrderService(OrderRepository orderRepository, CustomerClient customerClient, ProductClient productClient,
			InventoryClient inventoryClient) {
		this.orderRepository = orderRepository;
		this.customerClient = customerClient;
		this.productClient = productClient;
		this.inventoryClient = inventoryClient;
	}

	public Order placeOrder(Order order) {
		// Validate Customer
		CustomerDTO customer = customerClient.getCustomerById(order.getCustomerId());
		if (customer == null) {
			throw new RuntimeException("Customer Not Found");
		}

		// Validate Product
		ProductDTO product = productClient.getProductById(Long.valueOf(order.getProductCode()));
		if (product == null) {
			throw new RuntimeException("Product " + order.getProductCode() + " Not Found or Not Available");
		}

		// Check Inventory
		boolean inStock = inventoryClient.checkStock(Long.valueOf(order.getProductCode()), order.getQuantity());
		if (!inStock) {
			throw new RuntimeException("Insufficient stock for Product ID: " + order.getProductCode());
		}

		// Reserve Stock
		inventoryClient.reserveStock(Long.valueOf(order.getProductCode()), order.getQuantity());

		return createOrder(order);
	}

	public Order createOrder(Order order) {
		order.setCreatedAt(LocalDate.now());
		order.setStatus("CREATED");
		return orderRepository.save(order);
	}

	public Optional<Order> getOrderById(Long id) {
		return orderRepository.findById(id);
	}

	public Order cancelOrder(Long orderId) {
		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

		if (!"CREATED".equalsIgnoreCase(order.getStatus())) {
			throw new RuntimeException("Only CREATED orders can be cancelled");
		}

		// Release stock in Inventory Service
		inventoryClient.releaseStock(Long.valueOf(order.getProductCode()), order.getQuantity());

		order.setStatus("CANCELLED");
		return orderRepository.save(order);
	}

	public Order completeOrder(Long orderId) {
		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

		if (!"CREATED".equalsIgnoreCase(order.getStatus())) {
			throw new RuntimeException("Only CREATED orders can be completed");
		}

		// Deduct stock permanently in Inventory Service
		inventoryClient.deductStock(Long.valueOf(order.getProductCode()), order.getQuantity());

		order.setStatus("COMPLETED");
		return orderRepository.save(order);
	}

}

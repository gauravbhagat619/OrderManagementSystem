package com.bhagat.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.bhagat.orderservice.dto.ProductDTO;

@FeignClient(name="productservice", url="http://localhost:8083")
public interface ProductClient {
	
	@GetMapping("/api/products/{id}")
	ProductDTO getProductById(@PathVariable("id") Long id);
	
}

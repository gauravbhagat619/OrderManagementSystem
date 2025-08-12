package com.bhagat.orderservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.bhagat.orderservice.dto.CustomerDTO;

@FeignClient(name="customerservice", url="http://localhost:8082")
public interface CustomerClient {
	
	@GetMapping("/api/customers/{id}")
	CustomerDTO getCustomerById(@PathVariable("id") String id);
}

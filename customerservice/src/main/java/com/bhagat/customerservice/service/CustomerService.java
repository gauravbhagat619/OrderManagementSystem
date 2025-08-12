package com.bhagat.customerservice.service;

import java.util.List;

import com.bhagat.customerservice.model.Customer;

public interface CustomerService {
	
	Customer createCustomer(Customer customer);
	Customer getCustomerById(Long id);
	
	List<Customer> getAllCustomers();

}

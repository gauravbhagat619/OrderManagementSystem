package com.bhagat.productservice.service;

import java.util.List;

import com.bhagat.productservice.entity.Product;


public interface ProductService {
	
	public Product createProduct(Product product);
	
	public Product getProductById(Long id);
	
	public List<Product> getAllProducts();

}

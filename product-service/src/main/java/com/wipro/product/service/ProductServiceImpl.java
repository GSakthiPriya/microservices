package com.wipro.product.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.product.entity.Product;
import com.wipro.product.repository.ProductRepository;
@Service
public class ProductServiceImpl implements ProductService{
	@Autowired
	private ProductRepository productRepository;
	@Override
	public Product saveProduct(Product product) {
		return productRepository.save(product);
	}

}

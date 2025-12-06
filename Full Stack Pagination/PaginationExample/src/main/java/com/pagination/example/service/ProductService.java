package com.pagination.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.pagination.example.entity.Product;
import com.pagination.example.repository.ProductRepository;
import com.pagination.example.response.ProductResponse;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	public Page<Product> getAllProducts(int pageSize, int pageNumber) {
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		return productRepository.findAll(pageable);
	}
	
	public Page<Product> getAllProductWithPage(int pageSize, int pageNumber) {
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		return productRepository.getAllProductsPage(pageable);
	}
	
	public ProductResponse getProductWithCustomQuery(int pageSize, int pageNumber) {
		int offSet = pageNumber * pageSize;
		
		List<Product> products = productRepository.getProdustWithCustomQuery(pageSize, offSet);
		Long totatCount = productRepository.getTotalCount();
		
		return new ProductResponse(products, totatCount);
	}
}

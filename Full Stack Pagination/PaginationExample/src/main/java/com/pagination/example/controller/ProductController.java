package com.pagination.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pagination.example.entity.Product;
import com.pagination.example.response.ProductResponse;
import com.pagination.example.service.ProductService;

@RestController
@CrossOrigin(origins = "http://localhost:3000/")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	
	@GetMapping("/getProducts")
	public ResponseEntity<Page<Product>> getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		Page<Product> response = productService.getAllProducts(size, page);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/getProductsWithPage")
	public ResponseEntity<Page<Product>> getAllProductsWithPage(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		Page<Product> response = productService.getAllProductWithPage(size, page);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/getProductWithCustomQuery")
	public ResponseEntity<ProductResponse> getProductsWithCustomQuery(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		ProductResponse productResponse = productService.getProductWithCustomQuery(size, page);
		return ResponseEntity.ok(productResponse);
	}
}

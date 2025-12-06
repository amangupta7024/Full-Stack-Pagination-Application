package com.pagination.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Product {
	
	@Id
	private Long id;
	private String name;
	private Long price;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getPrice() {
		return price;
	}

	public void setPrice(Long price) {
		this.price = price;
	}

	public Product(Long id, String name, Long price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	public Product() { 
		
	}

}

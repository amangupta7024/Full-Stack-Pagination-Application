package com.pagination.example.response;

import java.util.List;

import com.pagination.example.entity.Product;

public class ProductResponse {
	
    private List<Product> content;
	private Long totalCount;
	
	public ProductResponse(List<Product> content, Long totalCount) {
		super();
		this.content = content;
		this.totalCount = totalCount;
	}
	
	public List<Product> getContent() {
		return content;
	}
	
	public void setContent(List<Product> content) {
		this.content = content;
	}
	public Long getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}

}

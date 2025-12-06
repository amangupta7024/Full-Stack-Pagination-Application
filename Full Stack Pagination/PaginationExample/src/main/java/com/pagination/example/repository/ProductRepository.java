package com.pagination.example.repository;

import java.util.List;

import org.hibernate.query.spi.Limit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pagination.example.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, PagingAndSortingRepository<Product, Long> {
	
	
	@Query(value = "Select * from product where id < 14", countName = "Select COUNT(*) from product where id < 14", nativeQuery = true) 
	Page<Product> getAllProductsPage(Pageable pageable);
	
	@Query(value = "Select * from product LIMIT :limit OFFSET :offSet" , nativeQuery =  true)
	List<Product> getProdustWithCustomQuery(@Param("limit") int limit, @Param("offSet") int offSet);
	
	@Query(value = "Select COUNT(*) from product" , nativeQuery =  true) 
	Long getTotalCount();
	
}

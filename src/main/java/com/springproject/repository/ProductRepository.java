package com.springproject.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springproject.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{

	public List<Product> findByprodCat_CategoryId(Integer categoryId);
	
	public List<Product> findByName(String name);
	
	public List<Product> findByProductId(Integer productId);
 }

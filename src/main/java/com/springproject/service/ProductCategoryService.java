package com.springproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springproject.entity.Product;
import com.springproject.entity.ProductCategory;
import com.springproject.repository.ProductCategoryRepository;
import com.springproject.repository.ProductRepository;

@Service
public class ProductCategoryService {
	
	@Autowired
	private ProductCategoryRepository productCategoryRepository;
	
	
	
	public List<ProductCategory> getAllProductCategories(){
		return productCategoryRepository.findAll();
	}
	
	

}

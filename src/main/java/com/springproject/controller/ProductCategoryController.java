package com.springproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springproject.entity.Product;
import com.springproject.entity.ProductCategory;
import com.springproject.service.ProductCategoryService;
import com.springproject.service.ProductService;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@RestController
@AllArgsConstructor
@NoArgsConstructor
public class ProductCategoryController {
	
	@Autowired
	private ProductCategoryService productCategoryService;
	


	@RequestMapping("/api/categories")
	public List<ProductCategory> getAllCategories(){
		return productCategoryService.getAllProductCategories();
	}
	
	
}

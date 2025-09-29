package com.springproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springproject.entity.Product;
import com.springproject.service.ProductService;

@RestController
public class ProductController {
	
	@Autowired
    private ProductService productService;

	@RequestMapping("/api/categories/{categoryId}")
	public List<Product> getProductByCategory(@PathVariable Integer categoryId){
		return productService.getProductByCategory(categoryId);
	}
	
	@RequestMapping("/api/search")
	public List<Product> getProductByName(@RequestParam String name){
		return productService.searchProductByname(name);
	}
	
	@RequestMapping("api/product/{id}")
	public List<Product> getProductById(@PathVariable("id") Integer productId){
		return productService.getProductById(productId);
	}
}

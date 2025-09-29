package com.springproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springproject.entity.Product;
import com.springproject.repository.ProductRepository;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	public List<Product> getProductByCategory(Integer categoryId){
		return productRepository.findByprodCat_CategoryId(categoryId);
	}
	public List<Product> searchProductByname(String name){
		return productRepository.findByName(name);
	}
	
	public List<Product> getProductById(Integer productId){
		return productRepository.findByProductId(productId);
	}
}

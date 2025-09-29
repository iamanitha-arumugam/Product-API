package com.springproject.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ProductDto {

	
	private Integer productId;
	private String name;
	
	private String productDesc;
	
    private String title;
    
	private Integer unitPrice;
    
	private String imageUrl;
    
	private String active;	
	
	private Integer unitsStock;
	
	private LocalDate dateCreated;
	private LocalDate lastUpdated;
}

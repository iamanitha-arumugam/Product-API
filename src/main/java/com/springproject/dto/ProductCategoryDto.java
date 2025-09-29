package com.springproject.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class ProductCategoryDto {

    private Integer categoryId;
	
	private String categoryName;
}

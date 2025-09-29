package com.springproject.entity;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name="product")
public class Product {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name = "product_id")
	private Integer productId;
	private String name;
	
	@Column(name="product_desc")
	private String productDesc;
	
    private String title;
    
    @Column(name = "unit_price")
	private Integer unitPrice;
    
    @Column(name = "image_url")
	private String imageUrl;
    
	private String active;
	
	@Column(name="units_stock")
	private Integer unitsStock;
	
	@CreationTimestamp
	@Column(name="date_created")
	private LocalDate dateCreated;
	
	@UpdateTimestamp
	@Column(name="last_updated")
	private LocalDate lastUpdated;
	
	@ManyToOne
	@JoinColumn(name="category_id")
	private ProductCategory prodCat;

}

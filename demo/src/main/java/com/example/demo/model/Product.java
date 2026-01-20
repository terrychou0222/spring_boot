package com.example.demo.model;

import java.util.Date;

import com.example.demo.constant.ProductCategory;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="product")
public class Product {
	
	
	
	
 @Id
  private Integer productid;
  private String productname;
  @Enumerated(EnumType.STRING)
  private ProductCategory category;
  private String imageurl;
  private Integer price;
  private Integer stock;
  private String description;
  private Date createddate;
  private Date lastmodifiedate;

}

package com.example.demo.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="product")
public class Product {
	
	
	
	
 @Id
  private Integer productId;
  private String productName;
  private String category;
  private String imageUrl;
  private Integer price;
  private Integer stock;
  private String description;
  private Date createdDate;
  private Date lastModifiedDate;

}

package com.example.demo.dto;



import com.example.demo.constant.ProductCategory;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequest {
	
	  @NotNull
	  private String productname;
	  @NotNull
	  private ProductCategory category;
	  @NotNull
	  private String imageurl;
	  @NotNull
	  private Integer price;
	  @NotNull
	  private Integer stock;
	  private String description;
	  


}

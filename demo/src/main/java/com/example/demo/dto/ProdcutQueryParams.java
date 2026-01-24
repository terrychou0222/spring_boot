package com.example.demo.dto;

import com.example.demo.constant.ProductCategory;

import lombok.Data;

@Data
public class ProdcutQueryParams {
	
	
	
	private ProductCategory productCategory;
	private String search;

}

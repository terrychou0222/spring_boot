package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProdcutQueryParams;
import com.example.demo.dto.ProductRequest;
import com.example.demo.model.Product;

import jakarta.validation.Valid;

public interface ProductSerivce {
	
	Product getProductById(Integer productid);
    Integer createProduct(ProductRequest productRequest);
    
    Integer deleteProductById(Integer productid);
    
    List<Product> getProductall(ProdcutQueryParams  ProdcutQueryParams   );
	void updateProduct(ProductRequest productRequest,Integer productid);
	
	
   
	
}

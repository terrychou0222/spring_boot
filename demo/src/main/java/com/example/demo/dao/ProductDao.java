package com.example.demo.dao;

import java.util.List;

import com.example.demo.dto.ProdcutQueryParams;
import com.example.demo.dto.ProductRequest;
import com.example.demo.model.Product;

public interface ProductDao {
	
	
	List<Product> getProductAll(ProdcutQueryParams  ProdcutQueryParams );
	Product getProductById (Integer id);
	Integer createProduct(ProductRequest productRequest);
	Integer  deleteProductById (Integer id);
	void updateProduct(ProductRequest productRequest,Integer productid);
	
	
	


}

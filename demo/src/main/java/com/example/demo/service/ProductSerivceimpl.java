package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.dao.ProductDao;
import com.example.demo.dto.ProdcutQueryParams;
import com.example.demo.dto.ProductRequest;
import com.example.demo.model.Product;

@Component
public class ProductSerivceimpl implements ProductSerivce {

	
@Autowired
private ProductDao productDao;
	
	
	@Override
	public Product getProductById(Integer productid) {
		
		return productDao.getProductById(productid);
	}

	//INSERT  product
	@Override
	public Integer createProduct(ProductRequest productRequest) {
		
		return productDao.createProduct(productRequest);
	}

	@Override
	public Integer deleteProductById(Integer productid) {
		
		return productDao.deleteProductById(productid);
	}

	@Override
	public List<Product> getProductall(ProdcutQueryParams ProdcutQueryParams ) {
	
		return productDao.getProductAll(ProdcutQueryParams );
	}

	@Override
	public void updateProduct(ProductRequest productRequest,Integer productid) {
		
		
	 productDao.updateProduct(productRequest,productid);
	}

	
	
		
			
		
	

}

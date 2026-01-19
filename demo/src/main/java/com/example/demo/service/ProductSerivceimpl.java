package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.dao.ProductDao;
import com.example.demo.model.Product;

@Component
public class ProductSerivceimpl implements ProductSerivce {

	
@Autowired
private ProductDao productDao;
	
	
	@Override
	public Product getProductById(Integer productid) {
		
		return productDao.getProductById(productid);
	}

	
	
		
			
		
	

}

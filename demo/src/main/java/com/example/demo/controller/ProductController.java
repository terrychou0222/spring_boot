package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Product;
import com.example.demo.service.ProductSerivce;

@RestController
public class ProductController {
	
	@Autowired
	private ProductSerivce productSerivce;
	
	
	@GetMapping("/productselect/{productid}")
	public  ResponseEntity<Product> getprodcutbyid(@PathVariable Integer productid){
		
		if(productSerivce.getProductById(productid) !=null) {
			
			return ResponseEntity.status(HttpStatus.OK).body(productSerivce.getProductById(productid));
		}
		else {
			
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

}

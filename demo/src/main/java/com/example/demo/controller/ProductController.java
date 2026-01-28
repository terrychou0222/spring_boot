package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.constant.ProductCategory;
import com.example.demo.dao.UserDao;
import com.example.demo.dao.UserDaoImpl;
import com.example.demo.dto.ProdcutQueryParams;
import com.example.demo.dto.ProductRequest;
import com.example.demo.model.Product;
import com.example.demo.model.User;
import com.example.demo.service.ProductSerivce;

import jakarta.validation.Valid;
import lombok.val;

@RestController
public class ProductController {
	
	
	@Autowired
	private UserDao userdao;
	
	@Autowired
	private ProductSerivce productSerivce;
	
	// search all
	@GetMapping("/productselectall")
	public ResponseEntity<List<Product>> getproductall(
			@RequestParam(required = false) ProductCategory category,
			@RequestParam(required= false) String search)
	{
//		System.out.println(category);
		ProdcutQueryParams prodcutQueryParams = new ProdcutQueryParams ();
		prodcutQueryParams.setProductCategory(category);
		prodcutQueryParams.setSearch(search);
		List<Product> productlist=productSerivce.getProductall(prodcutQueryParams);
		return  ResponseEntity.status(HttpStatus.OK).body(productlist);	
	}
	@GetMapping("/productselect/{productid}")
	public  ResponseEntity<Product> getprodcutbyid(@PathVariable Integer productid){
		
		if(productSerivce.getProductById(productid) !=null) {
			
			return ResponseEntity.status(HttpStatus.OK).body(productSerivce.getProductById(productid));
		}
		else {
			
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		
	
		
	}
	@GetMapping("/productsdelete/{id}")
	public  ResponseEntity<Integer> deleteproductsbyid(@PathVariable Integer id){
		
		Integer productid=productSerivce.deleteProductById(id);
		return ResponseEntity.status(HttpStatus.OK).body(productid);
		
	}
	@PostMapping("/products")
	public ResponseEntity<Product> createProduct(@RequestBody @Valid ProductRequest productRequest){
		
		Integer  productId= productSerivce.createProduct(productRequest);
		
		
		Product product=productSerivce.getProductById(productId);
		
		return   ResponseEntity.status(HttpStatus.CREATED).body(product);		
	}	
	@PostMapping("/productupdate/{productid}")
	public  ResponseEntity<Product> updateproductsbyid(@RequestBody ProductRequest productRequest,@PathVariable Integer productid){
		
		productSerivce.updateProduct(productRequest, productid);
		return  ResponseEntity.status(HttpStatus.OK).body(productSerivce.getProductById(productid));
	}
	
	
	@PostMapping("/usercreate")
	public ResponseEntity<Integer> usercreate(@RequestBody User user)
	{
		
		Integer userid=userdao.usercreate(user);
		return ResponseEntity.status(HttpStatus.OK).body(user.getUserid());
	}
	
	
	@GetMapping("/usergetall")
	public ResponseEntity<List<User>> usergetall(){
		
		List<User>userlist=userdao.getalluser();
		
		return ResponseEntity.status(HttpStatus.OK).body(userlist);
	}
	
	
	
	
	
	
	

}

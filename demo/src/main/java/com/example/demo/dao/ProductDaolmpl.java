package com.example.demo.dao;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import com.example.demo.constant.ProductCategory;
import com.example.demo.dto.ProdcutQueryParams;
import com.example.demo.dto.ProductRequest;
import com.example.demo.model.Product;
import com.example.demo.rowMapper.ProductRowMapper;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Component
public class ProductDaolmpl  implements ProductDao{
	
	
	
	private  static Map<String,Object> map=new HashMap<>();
	
	
	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Override
	public Product getProductById(Integer id) {
		String sql="select * from product where productid=:productid";
		
		
		
		map.put("productid",id);
		List<Product>productlist=namedParameterJdbcTemplate.query(sql,map, new ProductRowMapper());
		System.out.println("use sql:"+sql);
		System.out.println(productlist);
		if(productlist.size()>0) {
			return productlist.get(0);
			
			}
		else {
			System.out.println("dao:null");
			return null;
		}

	}
	//INSERT  product
	public Integer createProduct(ProductRequest productRequest) {
		

	 String sql="INSERT INTO product(productname,category,imageurl,price,stock,description,createddate,lastmodifiedate)"+"values(:productname,:category,:imageurl,:price,:stock,:description,:createddate,:lastmodifiedate)";
     
	 map.put("productname",productRequest.getProductname());
     map.put("category", productRequest.getCategory().toString());
     map.put("imageurl", productRequest.getImageurl());
     map.put("price",productRequest.getPrice());
     map.put("stock", productRequest.getStock());
     map.put("description",productRequest.getDescription());
     
     
     Date now =new Date();
     
     map.put("createddate", now);
     map.put("lastmodifiedate", now);
     
     
     
     KeyHolder keyholder=new GeneratedKeyHolder();
     namedParameterJdbcTemplate.update(sql,new MapSqlParameterSource(map),keyholder);
     
     
     return keyholder.getKey().intValue();
     
    
 
     
	}
//		delete by id
	@Override
	public Integer deleteProductById(Integer id) {
		
		
		String sql="delete from product where productid=:productid";
		
	
		map.put("productid", id);
		namedParameterJdbcTemplate.update(sql, map);
		
		return id;
		
		
	}
//	get all
	@Override
	public List<Product> getProductAll(ProdcutQueryParams ProdcutQueryParams  ) {
		
		String sql="Select * from product where 1=1";
		
		
		if(ProdcutQueryParams.getProductCategory()!=null) {
			
			sql=sql+" and category=:category";
			map.put("category",ProdcutQueryParams.getProductCategory().name());
			
		}
		
		if(ProdcutQueryParams.getSearch() !=null) {
			
			
			sql=sql+" and prdocutname like :search ";
			
			map.put("search","%"+ProdcutQueryParams.getSearch());
			
			
		List<Product>productlist=namedParameterJdbcTemplate.query(sql,map,new ProductRowMapper());
		
		return productlist;
			
			
			
			
			
			
		}
		
		
		
		List<Product>productlist=namedParameterJdbcTemplate.query(sql,map,new ProductRowMapper());
		
		return productlist;
		
		
		
		
	}
@Override
public void updateProduct(ProductRequest productRequest, Integer product) {
	     	   
	String sql =
		    "UPDATE product SET " +
		    "productname = :productname, " +
		    "category = :category, " +
		    "imageurl = :imageurl, " +
		    "price = :price, " +
		    "stock = :stock, " +
		    "description = :description, " +
		    
		    "lastmodifiedate = :lastmodifiedate " +
		    "WHERE productid = :productid";

	
	map.put("productid",product);
	 map.put("productname",productRequest.getProductname());
     map.put("category", productRequest.getCategory().toString());
     map.put("imageurl", productRequest.getImageurl());
     map.put("price",productRequest.getPrice());
     map.put("stock", productRequest.getStock());
     map.put("description",productRequest.getDescription());
     
 Date now =new Date();
     
   
     map.put("lastmodifiedate", now);
     
	namedParameterJdbcTemplate.update(sql,map);
	
}

	
	

	
	
	

}

package com.example.demo.rowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Locale.Category;

import org.springframework.jdbc.core.RowMapper;

import com.example.demo.constant.ProductCategory;
import com.example.demo.model.Product;

public class ProductRowMapper implements RowMapper<Product> {

	@Override
	public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
	
		
		
		Product product =new Product();
		product.setCategory(ProductCategory.valueOf(rs.getString("category")));	
		product.setProductid(rs.getInt("productid"));
		product.setProductname(rs.getString("productname"));
		
		product.setImageurl(rs.getString("imageurl"));
		product.setPrice(rs.getInt("price"));
		product.setStock(rs.getInt("stock"));
		product.setDescription(rs.getString("description"));
		product.setCreateddate(rs.getDate("createddate"));
		product.setLastmodifiedate(rs.getDate("lastmodifiedate"));
		
		return product;
	}

}

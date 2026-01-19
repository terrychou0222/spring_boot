package com.example.demo.rowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.example.demo.model.Product;

public class ProductRowMapper implements RowMapper<Product> {

	@Override
	public Product mapRow(ResultSet rs, int rowNum) throws SQLException {
		Product product =new Product();
		product.setProductId(rs.getInt("product_id"));
		product.setProductName(rs.getString("productName"));
		product.setCategory(rs.getString("category"));
		product.setImageUrl(rs.getString("imageUrl"));
		product.setPrice(rs.getInt("price"));
		product.setStock(rs.getInt("stock"));
		product.setDescription(rs.getString("description"));
		product.setCreatedDate(rs.getDate("createdDate"));
		product.setLastModifiedDate(rs.getDate("lastModifiedDate"));
		
		return null;
	}

}

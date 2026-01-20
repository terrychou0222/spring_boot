package com.example.demo.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;

import com.example.demo.model.Product;
import com.example.demo.rowMapper.ProductRowMapper;

@Component
public class ProductDaolmpl  implements ProductDao{
	
	
	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;


	@Override
	public Product getProductById(Integer id) {
		String sql="select * from product";
		
		Map<String,Object> map =new HashMap<>();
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

	
	
	

}

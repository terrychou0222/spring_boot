package com.example.demo.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import com.example.demo.model.User;
import com.example.demo.rowMapper.UserRowMapper;

@Component
public class UserDaoImpl  implements UserDao{

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	
	
	


	@Override
	public Integer usercreate(User user) {
		
		getalluser().get(1);
		
		String sql = "INSERT INTO user (username, password) " +
	             "VALUES (:username, :password)";
		 Map<String,Object> map= new HashMap<>();	
		map.put("username",user.getUsername());
		map.put("password", user.getPassword());
		 KeyHolder keyholder=new GeneratedKeyHolder();
	     namedParameterJdbcTemplate.update(sql,new MapSqlParameterSource(map),keyholder);
	     System.out.println(	getalluser().get(1));
	     
	     

		
		return keyholder.getKey().intValue();
	}





	@Override
	public List<User> getalluser() {
		String sql="SELECT * FROM user where 1=1";
		Map<String,Object> map= new HashMap<>();
	List<User>userlist= namedParameterJdbcTemplate.query(sql,map,new UserRowMapper());
	System.out.println("from userlist"+userlist);
		return userlist;
	}




















}
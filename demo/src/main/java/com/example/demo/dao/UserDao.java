package com.example.demo.dao;

import java.util.List;

import com.example.demo.model.User;

public interface UserDao {
	
	
	
	Integer usercreate(User user);
	List<User> getalluser();

}

package com.example.demo.model;

import jakarta.persistence.Id;
import lombok.Data;


@Data
public class User {
	
	@Id
	private Integer userid;
	private String username;
	private String  password;
	

}

package com.example.demo.tryy;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "student")
@Data
public class Student {

	@Id
	private Integer id;
	private String name;
	private  Integer age;
	
	
}

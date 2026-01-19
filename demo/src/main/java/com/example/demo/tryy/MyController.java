package com.example.demo.tryy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	
	@Autowired
	private NamedParameterJdbcTemplate  namedParameterJdbcTemplate;
	
	
	
	//新增
	@PostMapping("/test1")
	public String test1(@RequestBody Student student){
		String sql = "INSERT INTO student(id, name,age) VALUES (:aa,:bb,:cc)";
		Map<String,Object>map =new HashMap<>();
		map.put("aa", student.getId()) ;
		map.put("bb", student.getName());
		map.put("cc",student.getAge());
		namedParameterJdbcTemplate.update(sql, map);
		System.out.println(sql);
		System.out.println(map);
		return "inserts sql";}
		
		
    //update
	@PostMapping("/update/{id}")
	public String test2( @PathVariable Integer id
,			@RequestBody Student student) {
	
		if (selectbyid(id).isEmpty()) {
			return "no found this id";
			
		}
		else {	
		String sql="Update  student  set name=:student_name, age=:student_age where id="+id;
		Map<String,Object>map =new HashMap<>();
		map.put("student_name", student.getName()) ;
		map.put("student_age", student.getAge());
		namedParameterJdbcTemplate.update(sql, map);
		return "update sql";
		}	
	}
	
	
	@GetMapping("/select")
	public List<Student> selectall() {
		String sql="select * from student";
		Map<String,Object> map= new HashMap<>();
		StudentRowMapper rowMapper =new StudentRowMapper();
		List<Student>student_list=namedParameterJdbcTemplate.query(sql, map, rowMapper);
		return student_list;
		
	}
	@GetMapping("/select/{id}")
	public List<Student> selectbyid(@PathVariable Integer id) {
		String sql="select * from student where id="+id;
		Map<String,Object> map= new HashMap<>();
		StudentRowMapper rowMapper =new StudentRowMapper();
		List<Student>student_list=namedParameterJdbcTemplate.query(sql, map, rowMapper);
		return student_list;
		
	}
	
	

}

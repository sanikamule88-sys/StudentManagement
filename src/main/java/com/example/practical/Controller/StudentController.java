package com.example.practical.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.practical.Entity.Student;
import com.example.practical.Service.StudentService;

@RestController
public class StudentController 
{
	@Autowired
	StudentService service;
	
  @PostMapping("addStudent")
	String addStudent(@RequestBody Student s) 
	{
		 service.SaveStudent(s);
		 return"Saved";
	  
	}
	
}

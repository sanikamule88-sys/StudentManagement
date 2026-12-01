package com.example.practical.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.practical.Entity.Student;
import com.example.practical.repo.StudentRepo;
@Service
public class StudentServiceImpl implements StudentService
{
	@Autowired
    StudentRepo studentRepo;
	
	
	@Override
	public void SaveStudent(Student s) 
	{

		if(s.getAddress().equals("pune")) {
		studentRepo.save(s);
		}
		
	}

}

package com.example.practical.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.practical.Entity.Student;

public interface StudentRepo extends JpaRepository<Student,Integer >
{

	
	
}

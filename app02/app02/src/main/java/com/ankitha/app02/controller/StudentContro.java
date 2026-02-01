package com.ankitha.app02.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ankitha.app02.model.StudentTable;
import com.ankitha.app02.repo.StudentRepo;


@RestController
public class StudentContro  {
	@Autowired
	StudentRepo studentrepo;
	
	@PostMapping("/insert")
	StudentTable insertStudent(@RequestBody StudentTable s)
	{
//		studenttable s1=null;
//		studentrepo.save(sl);
		
		 return studentrepo.save(s);
		
	}
	@GetMapping("/getStudent")
	List<StudentTable> getStudent()
	{
		
		return studentrepo.findAll();
	}

}

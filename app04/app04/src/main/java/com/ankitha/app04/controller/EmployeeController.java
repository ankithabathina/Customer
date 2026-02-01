package com.ankitha.app04.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ankitha.app04.model.Employee;
import com.ankitha.app04.repo.Repo;
@Controller
@RequestMapping("/api/v1")
public class EmployeeController {
	@Autowired
	Repo repo;
	
	@PostMapping("/insertEmp")
	Employee getEmployeebyid(@ModelAttribute Employee e)
	{
		return  repo.save(e);
	}
	@GetMapping("/getemp")
	   List<Employee> getEmp()
		{
			 return repo.findAll();
		}
	@GetMapping("/getEmpById/{id}")
	Optional<Employee> getEmpById(@PathVariable("id") int id)
		{
		
		     return repo.findById(id);
			
		}
	
		@DeleteMapping("/deleteEmp/{id}")
		String deleteEmp(@PathVariable("id") int id)
		{
			
		 repo.findById(id);
		 return "deleted successfully";
		
	}
		@GetMapping("/getEmpByEmail/{email}")
		Employee getEmpByEmail(@PathVariable("email") String email)
		{
			return repo.findByEmail(email);
		}
	@PutMapping("/updateEmp/{id}")
	Employee updateEmp(@PathVariable("id") int id ,@RequestBody Employee employee)
	{
		Optional<Employee> prevemp=repo.findById(id);
		
		Employee  prev1=prevemp.get();
		
	prev1.setAddress(employee.getEmail());
	repo.save(prev1);
	return prev1;
		
	}
	
	
}

package com.ankitha.app03.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ankitha.app03.model.Employee;

@Repository
public interface EmployeeInterface extends JpaRepository<Employee,Integer>
{
	
    abstract Employee findByEmail(String email);
}

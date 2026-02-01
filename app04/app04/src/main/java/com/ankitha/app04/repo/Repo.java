package com.ankitha.app04.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ankitha.app04.model.Employee;

public interface Repo  extends JpaRepository<Employee,Integer>{

	Employee findByEmail(String email);

}

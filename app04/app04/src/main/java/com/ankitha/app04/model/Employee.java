package com.ankitha.app04.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="employeetable")
@Data	
public class Employee {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	
	int id;
	String empname;
	long   phone;
	String  email;
	
	int pincode;
	String address;
	int countrycode;
	int statecode;
	
	

}

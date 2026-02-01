package com.ankitha.app03.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ankitha.app03.model.Employee;
import com.ankitha.app03.repo.EmployeeInterface;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {
	@Autowired
	EmployeeInterface employeeinterface;

	@GetMapping("/getEmp")
	List<Employee> getEmployeeDetails() {
		return employeeinterface.findAll();
	}
	
	@PatchMapping("/update/{id}")
	public Employee patchEmployee(@PathVariable Integer id, @RequestBody Map<String, Object> updates) {

	    Employee emp = employeeinterface.findById(id).get();

	    if (updates.containsKey("name")) emp.setName((String) updates.get("name"));
	    if (updates.containsKey("email")) emp.setEmail((String) updates.get("email"));
	    if (updates.containsKey("pincode")) emp.setPincode((Integer) updates.get("pincode"));

	    return employeeinterface.save(emp);
	}


	@DeleteMapping("/deleteEmp/{id}")
	public String deleteEmp(@PathVariable(value="id") Integer id)
	{
		employeeinterface.deleteById(id);
	
	return "employee deleted successfully for id :" +id;
}

	
	@PutMapping("/updateEmp/{id}")
	public ResponseEntity<Employee> updateEmployee(
			@PathVariable(value = "id") Integer id,
			@RequestBody Employee EmployeeDetails) throws ResponseNotFoundException
	{
        Employee employee=employeeinterface.findById(id).orElseThrow(
        		
        		()->  new ResponseNotFoundException("exception not found   " + id ));
        		employee.setName(EmployeeDetails.getName());
        		employee.setEmail(EmployeeDetails.getEmail());
        		employee.setPassword(EmployeeDetails.getPassword());
        		employee.setPincode(EmployeeDetails.getPincode());
        
        
        final Employee UpdateEmployee=employeeinterface.save(employee);
        
		return ResponseEntity.ok(UpdateEmployee);

	}

	@PostMapping("/insertEmp")
	Employee insertEmployee(@RequestBody Employee e) {
		return employeeinterface.save(e);
	}

}

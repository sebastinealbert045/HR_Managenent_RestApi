package controller;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.EmployeeModel;

@RestController
@RequestMapping("Employee")
public class EmployeeController {
  private Map<Integer,EmployeeModel>employeeMap=new HashMap<>();
  
  //create-post
  @PostMapping
  public EmployeeModel addEmployee(@RequestBody EmployeeModel employee) {
	  employee.setSalary(employee.getSalary());
	  employeeMap.put(employee.getId(),employee);
	  return employee;
  }
  
  //Read All-Get
  @GetMapping
  public Collection<EmployeeModel>getAllEmployee(){
	  return employeeMap.values();
	  
  }
  //Read By Id-Get
  @GetMapping("/{id}")
  public Object getEmployeeById(@PathVariable int id) {
	  EmployeeModel emp=employeeMap.get(id);
	  if(emp==null) {
		  return"Employee not found..!!";
	  }
	  else {
		  return emp;
	  }
  }
  
  //Update-Put
  @PutMapping("/{id}")
  public Object updateEmployee(@PathVariable int id,@RequestBody EmployeeModel updateEmp) {
	  EmployeeModel existing=employeeMap.get(id);
	  if(existing==null) {
		  return"Employee not found..!!";
	  }
	  //update Name
	  if(updateEmp.getName()!=null) {
		  existing.setName(updateEmp.getName());
	  }
	  //Department cannot change
	  if(updateEmp.getDept()!=null && !updateEmp.getDept().equals(existing.getDept())) {
		  return "Deptment Cannot be changed..!!";
	  }
	  //Promotion rule
	  if(updateEmp.getDesign()!=null) {
		  if(updateEmp.getSalary()<=existing.getSalary()) {
			  return "Salary must increase to change Designation";
		  }
		  existing.setDesign(updateEmp.getDesign());
	  }
	  //salary update
	  if(updateEmp.getSalary()>0) {
		  existing.setSalary(updateEmp.getSalary());
	  }
	  return existing;
  }
  //Delete-delete
  @DeleteMapping("/{id}")
  public String deleteEmployee(@PathVariable int id) {
	  if(employeeMap.remove(id)!=null) {
		  return"Employee deleted successfully";
		  
	  }
	  return"Employee not found";
  }
  
  
  
  
  
  
  
  
  
  
  
}

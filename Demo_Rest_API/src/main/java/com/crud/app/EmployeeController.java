package com.crud.app;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vk.enable.scheduling.chrone.job.Employee;
import com.vk.enable.scheduling.chrone.job.EmployeeRepository;

@RestController
@RequestMapping("/empcall")
public class EmployeeController{

@Autowired
private EmployeeRepository emprepo;




@PostMapping("/savedata")
public Employee savedata(@RequestBody Employee emp){


   emprepo.save(emp);
   
   return emp;

}


@GetMapping("/getdata")
public List<Employee> getdata(Employee emp){
	
  

   
    
	return emprepo.findAll();

}



@PutMapping("/updatedata/{id}")
public Employee updatedata(@RequestBody  Employee emp, @PathVariable Long id){
     
	emp.setId(id);
   
   emprepo.save(emp);
   
   return emp;
}




@DeleteMapping("/removedata/{id}")
public Employee removedata(Employee emp, @PathVariable Long id ){


   emprepo.deleteById(id);

   
   return emp;
}


}





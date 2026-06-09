package com.vk.enable.scheduling.chrone.job;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	List<Employee> findByDateofBirth(LocalDate date);

	
	//List<Employee> findByDateofBirth(LocalDate date);
	//List<Employee> findByDateOfBirth(LocalDate date);

	//List<Employee> findByDateofBirth(LocalDate date);
	
	

}

package com.vk.enable.scheduling.chrone.job;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BirthdatSchedular {

    private final DemoApplication demoApplication;
	
	@Autowired
	private EmployeeRepository emprepo;


    BirthdatSchedular(DemoApplication demoApplication) {
        this.demoApplication = demoApplication;
    }
	
	
	
	@Scheduled(cron = "0 27 19 * * ?")		
	public void  sendBirthdayemail() {
		
		LocalDate date=LocalDate.now();
		//DateofBirth
	 List<Employee> emplist= emprepo.findByDateofBirth(date);
	 
//	 List<Employee> employees =
//			 emprepo.findByDateOfBirth(date);
	 
	System.out.println("Sending birthday mail to vijay");
	 emplist.forEach(emp-> System.out.println("Happy Birth day to You : " + emp.getEmpName()));
		
		
		
		
	}
	
	
	

}
